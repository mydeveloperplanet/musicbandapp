---
name: robotframework-e2e
description: >
  Writes and runs Robot Framework end-to-end tests that drive the browser through the Browser
  library (Playwright), packaged as a self-contained runner image built with the fabric8
  docker-maven-plugin and run against locally built application images in a Docker Compose
  landscape. Implements the tests of the Software Test Description (STD) one suite per STD test,
  resets the database and loads the STD data set before each test. Use when the user asks to
  "write robot tests", "create e2e tests", "automate the STD", "implement test STD.Txx in Robot
  Framework", "set up an e2e-test module", "Robot Framework with Playwright", or mentions Robot
  Framework, Browser library, rfbrowser or end-to-end system tests.
---

# Robot Framework end-to-end tests

Automate the tests of the STD as black-box Robot Framework suites that use the application through
the browser, like a real user, against the real application image and a real PostgreSQL database.

The result is a Maven module `e2e-test/` in the project root. It builds a **runner image** that
contains every Robot Framework and Playwright dependency, so nothing has to be installed on the host
apart from Docker and Maven.

## Principles

- **Local images only.** The user builds every image (`mvn clean package io.fabric8:docker-maven-plugin:build`). The run
  script never builds, pulls or pushes images. It only checks that they exist and stops with a clear
  message when one is missing.
- **The STD is the authority.** Each STD test becomes one suite, and each STD case becomes one Robot
  test. The STD IDs are used as tags, and every STD step appears as a comment above the keywords
  that carry it out. Do not invent behaviour the STD does not describe. Ask instead.
- **Every test starts from a known database.** Before each test, all application tables are
  truncated and the STD data set of that test is loaded. Tests never depend on each other or on
  execution order.
- **English** for suites, keywords, documentation and comments.
- **No company-, product- or environment-specific names** in the reusable parts (keywords, scripts).
  Project names appear only where the project needs them (image names, database names).

## Inputs

Read these before writing anything:

| Input | Typical location | Used for |
|---|---|---|
| STD test preparations | `docs/std/03-test-preparations.md` | Data sets (DS-n), placeholders, manual-only tests |
| STD tests | `docs/std/04-test-descriptions/4.2-tests/` | Suites, cases, steps, expected results |
| OpenAPI spec | `api/openapi.yaml` | Values for placeholders such as `<MAX_TITLE>` |
| Liquibase changelogs | `backend/src/main/resources/db/changelog/` | Table and column names for the data set SQL |
| Frontend | `frontend/src/**/*.vue` | `data-testid` attributes, roles, labels, i18n texts |
| Compose / Docker module | `docker/compose.yaml`, `docker/pom.xml` | App image name, ports, database settings |

If the STD, a data set, or a `data-testid` the test needs is missing or ambiguous, stop and ask
the user. Do not guess. If the frontend has no `data-testid` for an element, propose adding one
rather than writing a fragile CSS or XPath selector.

## Workflow

### 1. Prerequisites in the application

The landscape waits until the application reports healthy through Spring Boot Actuator, on a
management port that is **separate from the application port**. Check that the backend has:

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

```properties
management.server.port=8090
management.endpoints.web.exposure.include=health
management.endpoint.health.probes.enabled=true
```

If any of this is missing, add it and tell the user. Only expose `health`, because that is all the
tests need.

### 2. Scaffold the module (only when `e2e-test/` does not exist)

Copy the templates from `references/` and replace the `{{...}}` placeholders:

| Template | Destination |
|---|---|
| `references/pom.xml` | `e2e-test/pom.xml` |
| `references/Containerfile` | `e2e-test/Containerfile` |
| `references/requirements.txt` | `e2e-test/requirements.txt` |
| `references/entrypoint.sh` | `e2e-test/entrypoint.sh` |
| `references/robocop.toml` | `e2e-test/robocop.toml` |
| `references/compose.yaml` | `e2e-test/compose.yaml` |
| `references/run-e2e-tests.sh` | `e2e-test/run-e2e-tests.sh` (make executable) |
| `references/gitignore` | `e2e-test/.gitignore` |
| `references/README.md` | `e2e-test/README.md` |
| `references/__init__.robot` | `e2e-test/tests/__init__.robot` |
| `references/common.resource` | `e2e-test/tests/resources/common.resource` |
| `references/database.resource` | `e2e-test/tests/resources/database.resource` |
| `references/reset.sql` | `e2e-test/testdata/reset.sql` |
| `references/manual-test-cases.md` | `e2e-test/tests/manual-test-cases.md` |
| `references/example.robot` | Pattern only. Do not copy it as is. |

Placeholders (take the values from the existing `docker/pom.xml`, `docker/compose.yaml` and root `pom.xml`):

| Placeholder | Meaning | Example |
|---|---|---|
| `{{GROUP_ID}}` | Maven groupId of the root pom | `com.example.app` |
| `{{PARENT_ARTIFACT_ID}}` | artifactId of the root pom | `app` |
| `{{VERSION}}` | Project version | `0.0.1-SNAPSHOT` |
| `{{APP_NAME}}` | Short lowercase project name | `app` |
| `{{APP_IMAGE}}` | Application image name built by the docker module (no tag) | `app` |
| `{{APP_PORT}}` | Host port of the application | `8088` |
| `{{MGMT_PORT}}` | Host and container port of the actuator | `8090` |
| `{{DB_NAME}}` / `{{DB_USER}}` / `{{DB_PASSWORD}}` | Local test database settings | `app` |
| `{{DB_PORT}}` | Host port of PostgreSQL for the runner; avoid 5432 so a dev database does not clash | `55432` |
| `{{POSTGRES_IMAGE}}` | Same PostgreSQL image as `docker/compose.yaml` | `postgres:18-alpine` |
| `{{LOCALE}}` | Browser locale matching the frontend default | `en-US` |

`{{.Name}}` in `run-e2e-tests.sh` is a Docker format string, not a placeholder. Leave it as is.

Then:
- Add `<module>e2e-test</module>` to the root `pom.xml`, **after** the docker module.
- The fabric8 plugin version is managed in the root `pluginManagement`. Reuse it rather than
  pinning it again.
- Keep the pinned versions in `requirements.txt`. If you bump them, check PyPI for the latest
  release first.

### 3. Data sets

For every data set the STD defines (for example `DS-0`, `DS-1`), create
`e2e-test/testdata/ds-<n>-<short-name>.sql`, with the header comment `-- DS-<n> <STD title>`. Rules:
- Plain `INSERT` statements that match the STD values exactly. Use the Liquibase changelogs for
  table and column names. Never create or alter tables, because Liquibase owns the schema.
- Use explicit primary keys only when the tests refer to them. Otherwise let the database generate
  them. `reset.sql` restarts the identities, so generated IDs are predictable.
- Insert in foreign key order (parents first).
- An "empty" data set is a file with only the header comment.
- `reset.sql` is generic. It truncates every table in the `public` schema except the Liquibase
  tables. Do not list tables in it.

### 4. Suites

One file per STD test: `e2e-test/tests/STD/<STD-ID>-<kebab-title>.robot`, with every `.` in
the STD ID replaced by `-` (for example `STD.T01` → `STD-T01-view-repertoire.robot`). Robot
Framework derives the suite name from the file name, and Robocop does not allow `.` in suite
names. Follow `references/example.robot`:

- `Documentation`: the STD ID and title, then the objective, then the test design technique and
  the covered requirements, as in the STD.
- `Metadata    STD    <STD-ID>` (the ID exactly as in the STD, with dots).
- `Test Tags    <STD-ID>`. Each test also gets `[Tags]` with its own STD case ID.
- The test name is the STD case ID followed by the case title. Copy the case ID exactly as the
  STD writes it (for example `STD.T01-TC01 Empty repertoire`); do not invent another ID format.
- An STD test without cases (for example a checklist test) becomes one Robot test named after the
  STD test, without `[Tags]`: `Test Tags` already sets its ID, and a repeated tag is a lint finding.
- `Test Setup    Start Test With Data Set    DS-<n>` (or per test, when cases use different data
  sets). This resets the database, loads the data set and opens a fresh browser context.
- The body has one comment per STD step (`# 1. ...`) above the keywords that carry it out.
  Expected results become assertions.
- Put keywords that are used in more than one suite in a resource under `tests/resources/` (one
  resource per functional area, for example `songs.resource`). Keywords used only once stay in the
  suite's `*** Keywords ***` section.
- STD placeholders (`<MAX_TITLE>`, …) become variables with the values from the OpenAPI spec, in the
  resource of their area. Add a comment that points to the spec property.

Manual-only STD tests or cases (for example tests that need physical devices, a separate server or
a human judgement) are still added as a suite or test so that they show up in the report. Their
body is:

```robot
    Manual Test    <reason>
```

Record the reason in `tests/manual-test-cases.md` as well.

### 5. Browser library rules

- Locators in order of preference: `data-testid` (`css=[data-testid="song-row"]`), then role with
  accessible name (`role=button[name="Save"]`), then label or text. Avoid structural CSS and XPath.
- Define locators as variables in the resource for their area, not inline in tests.
- **Never use `Sleep`.** Rely on Browser's auto-waiting and assertion retries
  (`Get Text    ${loc}    ==    value`, `Get Element Count    ${loc}    ==    3`,
  `Wait For Elements State    ${loc}    visible`).
- Use `Fill Text` for inputs, and `Fill Secret` for passwords (with the variable name as `$var`).
- Assert both what the user sees and the outcome, for example the row appears in the list **and**
  stays there after a `Reload`. Verify persisted state through the UI. Use database assertions
  (`database.resource`) only when the STD explicitly checks stored data that the UI cannot show.
- Texts that are visible to the user come from the frontend i18n messages. Copy them exactly.

### 6. Lint

The suites are linted with Robocop (pinned in `requirements.txt`), using the rules in
`e2e-test/robocop.toml`. Any finding, including INFO, fails the run.

After **every** change under `e2e-test/tests/`, format first and then lint:

```shell
robocop format --config e2e-test/robocop.toml e2e-test/tests
robocop check --config e2e-test/robocop.toml e2e-test/tests
```

Use the pinned version: run these commands inside the runner image (see `e2e-test/README.md`).
Use a local install only if it has exactly the version in `requirements.txt`.

- Fix every finding in the code. Do not change `robocop.toml` to make a finding go away. If a rule
  really does not fit the project, propose the change to the user.
- Suppress a single finding (`# robocop: off=<rule>`) only when it cannot be fixed, and put the
  reason on the same line.
- The rules support the conventions of this skill. For example, `Sleep` is reported, unused keywords
  and imports are reported, and every keyword and resource needs `[Documentation]`.

At the start of every run, `entrypoint.sh` runs `robocop check` (no formatting). A finding stops the
run before any browser starts, and there is no option to skip this check.

### 7. Run and fix

Tell the user to build the images, then run the suite:

```shell
mvn clean package io.fabric8:docker-maven-plugin:build   # in the project root: app image and runner image
e2e-test/run-e2e-tests.sh                                # all suites
e2e-test/run-e2e-tests.sh --include STD.T01
```

- Use the full plugin coordinates in the project root: the root pom only has the plugin in
  `pluginManagement`, so the `docker:` prefix does not resolve there.
- After changing only the tests, rebuilding the runner image is enough:
  `cd e2e-test && mvn clean package docker:build` (the prefix resolves inside the module).
- Always build with `clean`. The fabric8 plugin expands the build context into `target/docker/`
  without emptying it, so renamed or deleted suites would otherwise stay in the image.

Run the suite yourself when Docker is available, and fix the tests until they pass. The run lints
first, so lint findings appear before any test result. A test that
fails because the application does not do what the STD says is a **finding**. Report it to the user
and do not weaken the assertion. Results are written to `e2e-test/robot/results/` (`log.html`,
`report.html`, and screenshots of failed tests), and container logs to `e2e-test/logs/`.

## Checklist before finishing

- [ ] Every STD test and case in scope has a suite or test with matching tags. Manual ones use `Manual Test`.
- [ ] Every data set the suites use exists in `testdata/` and matches the STD.
- [ ] No `Sleep`, no hard-coded URLs (use `${BASE_URL}`), no inline locators in tests.
- [ ] Shared keywords are in resources, and the suites read like the STD steps.
- [ ] `robocop format` leaves nothing to change and `robocop check` reports no findings.
- [ ] `robot --dryrun tests` passes (inside the runner image: `run-e2e-tests.sh --dryrun`).
- [ ] The full run passes, or the remaining failures are reported to the user as findings.
