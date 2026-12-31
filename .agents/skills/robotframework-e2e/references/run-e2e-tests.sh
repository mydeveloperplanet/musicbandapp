#!/usr/bin/env bash
set -euo pipefail

# Runs the end-to-end suite against locally built images:
#   * the application image  ({{APP_IMAGE}}:${APP_TAG})
#   * the runner image       ({{APP_IMAGE}}-e2e:${E2E_TAG})
# Build both first, in the project root:
#   mvn clean package io.fabric8:docker-maven-plugin:build
#
# Optional environment variables:
#   APP_TAG   tag of the application image (default: latest)
#   E2E_TAG   tag of the runner image      (default: latest)
#
# Arguments are passed on to Robot Framework (--include, --suite, --test, --dryrun, ...).

script_dir="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "${script_dir}"

export APP_IMAGE="{{APP_IMAGE}}:${APP_TAG:-latest}"
runner_image="{{APP_IMAGE}}-e2e:${E2E_TAG:-latest}"
runner_container="{{APP_NAME}}-e2e-runner"
app_url="http://localhost:{{APP_PORT}}"
health_url="http://localhost:{{MGMT_PORT}}/actuator/health"
published_ports=({{APP_PORT}} {{MGMT_PORT}} {{DB_PORT}})
log_dir="./logs"
results_dir="./robot/results"

compose() {
  docker compose -f ./compose.yaml "$@"
}

# Every run starts from empty artifact directories, so the artifacts describe this run only.
rm -rf "${log_dir}" "${results_dir}"
mkdir -p "${log_dir}" "${results_dir}"
# The runner may map to a host uid that does not own this directory (rootless Docker),
# so make it world-writable for output.xml/log.html/report.html.
chmod 0777 "${results_dir}"

# Runs only via the EXIT trap.
# shellcheck disable=SC2317,SC2329
cleanup() {
  echo "==> Collecting container logs and stopping the landscape..."
  local container
  for container in $(compose ps --all --format '{{.Name}}' 2>/dev/null || true); do
    docker logs "${container}" >"${log_dir}/${container}.log" 2>&1 || true
  done
  docker logs "${runner_container}" >"${log_dir}/${runner_container}.log" 2>&1 || true
  docker rm --force "${runner_container}" >/dev/null 2>&1 || true
  compose down --volumes --remove-orphans >/dev/null 2>&1 || true
}

port_in_use() {
  (exec 3<>"/dev/tcp/127.0.0.1/$1") 2>/dev/null
}

echo "==> Preflight..."
for image in "${APP_IMAGE}" "${runner_image}"; do
  if ! docker image inspect "${image}" >/dev/null 2>&1; then
    echo "Error: ${image} is not in the local Docker image store." >&2
    echo "       Build it first with 'mvn clean package io.fabric8:docker-maven-plugin:build' in the project root." >&2
    exit 1
  fi
done

# An aborted run leaves its containers behind; remove them, then make sure nothing else
# holds the published ports.
docker rm --force "${runner_container}" >/dev/null 2>&1 || true
compose down --volumes --remove-orphans >/dev/null 2>&1 || true
blocked=""
for port in "${published_ports[@]}"; do
  if port_in_use "${port}"; then
    blocked+=" ${port}"
  fi
done
if [ -n "${blocked}" ]; then
  echo "Error: host port(s)${blocked} are in use by something outside this run." >&2
  echo "       Find the holder with 'ss -ltnp' or 'docker ps' and stop it, then run again." >&2
  exit 1
fi

trap cleanup EXIT

echo "==> Starting the landscape (${APP_IMAGE})..."
if ! compose up --detach --wait; then
  echo "Error: the landscape did not become healthy." >&2
  exit 1
fi
curl -fsS -o /dev/null "${health_url}"
echo "    Application is up on ${app_url}."

echo "==> Running robot tests (${runner_image})..."
# Host networking, so the browser reaches the application on the same localhost origin as a
# tester would, and the database on its published port. Running as the host uid (in group 0,
# which the image grants access) keeps the results removable by the user that started the run.
exit_code=0
docker run --name "${runner_container}" --network host --cap-drop ALL \
  --user "$(id -u):0" --env HOME=/tmp \
  --env "APP_BASE_URL=${app_url}" \
  --env "DB_HOST=localhost" --env "DB_PORT={{DB_PORT}}" \
  --volume "${script_dir}/robot/results:/opt/app-root/src/results:z" \
  "${runner_image}" "$@" || exit_code=$?

echo "==> Robot tests finished with exit code ${exit_code}."
exit "${exit_code}"
