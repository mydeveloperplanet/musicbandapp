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
├── entrypoint.sh         # entrypoint of the runner image (robot with fixed options)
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
mvn clean package docker:build
```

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

## Manual tests

Tests that cannot be automated call `Manual Test` with a reason. They are reported as skipped and
tagged `manual`, and are listed in `tests/manual-test-cases.md`.
