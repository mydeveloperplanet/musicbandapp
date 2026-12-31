# e2e-test

End-to-end tests of {{APP_NAME}}, written in **Robot Framework** and driving the browser through
the **Browser library** (Playwright). Each suite implements one test of the STD (`docs/std`).

The module builds a **self-contained runner image** with every Robot Framework and Playwright
dependency, so the suite needs nothing on the host apart from Docker and Maven.

## Folders

```
.
├── Containerfile         # ubi-minimal + Python/Node + Robot Framework + Browser library + chromium
├── requirements.txt      # pinned Python dependencies
├── entrypoint.sh         # entrypoint of the runner image (robocop check, then robot with fixed options)
├── robocop.toml          # Robocop lint and format rules
├── pom.xml               # image build (fabric8 docker-maven-plugin)
├── compose.yaml          # landscape the suites run against (application + PostgreSQL)
├── run-e2e-tests.sh      # orchestrated run (landscape + suite)
├── testdata/             # reset.sql and one SQL file per STD data set (ds-<n>-*.sql)
└── tests/
    ├── __init__.robot
    ├── resources/        # shared keywords and locators
    ├── STD/              # one suite per STD test
    └── manual-test-cases.md
```

## Build the images

Both the application image and the runner image are built locally, in the project root:

```shell
mvn clean package io.fabric8:docker-maven-plugin:build
```

The full plugin coordinates are needed in the project root, where the plugin is only in
`pluginManagement`. After changing only the tests, rebuild just the runner image:

```shell
cd e2e-test && mvn clean package docker:build
```

Always build with `clean`: the plugin expands the build context into `target/docker/` without
emptying it, so renamed or deleted suites would otherwise stay in the image.

## Run the suite

```shell
e2e-test/run-e2e-tests.sh                       # all suites
e2e-test/run-e2e-tests.sh --include STD.T01     # one STD test
e2e-test/run-e2e-tests.sh --exclude manual
e2e-test/run-e2e-tests.sh --dryrun              # syntax and keyword check only
APP_TAG=0.0.1-SNAPSHOT e2e-test/run-e2e-tests.sh
```

The script checks that both images exist locally (it never builds or pulls). It then starts the
landscape, waits until the actuator reports healthy, runs the suite and tears everything down.
Before each test the database is reset and the STD data set of that test is loaded.

The run uses the host ports {{APP_PORT}} (application), {{MGMT_PORT}} (actuator) and {{DB_PORT}} (PostgreSQL)
and refuses to start when they are in use. Artifacts are written to two git-ignored directories:

- `robot/results`: `output.xml`, `log.html`, `report.html` and screenshots of failed tests.
- `logs`: the output of every container of the run.

## Lint

The suites are linted with [Robocop](https://robocop.dev), using the rules in `robocop.toml`. Every
run starts with `robocop check` inside the runner image, and any finding fails the run before a
browser starts. After changing the tests, format and lint them with the pinned version from the
runner image:

```shell
docker run --rm --user "$(id -u):0" --entrypoint robocop -v "$PWD/e2e-test:/work" -w /work {{APP_IMAGE}}-e2e:latest \
    format --config robocop.toml tests
docker run --rm --user "$(id -u):0" --entrypoint robocop -v "$PWD/e2e-test:/work" -w /work {{APP_IMAGE}}-e2e:latest \
    check --config robocop.toml tests
```

Fix findings in the code. Suppress a finding (`# robocop: off=<rule>`) only with a reason next to it.

## Manual tests

Tests that cannot be automated call `Manual Test` with a reason. They are reported as skipped and
tagged `manual`, and are listed in `tests/manual-test-cases.md`.
