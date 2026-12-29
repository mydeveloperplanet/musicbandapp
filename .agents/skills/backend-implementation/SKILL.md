---
name: backend-implementation
description: Implements the Spring Boot backend API-first. First defines the OpenAPI spec (api/openapi.yaml) following the Zalando RESTful API guidelines and waits for user review, then implements controllers, services and JdbcClient repositories with Liquibase migrations, unit tests and Testcontainers integration tests using AssertJ, keeps the Taikai architecture tests green without changing them, kills PIT mutants and checks OWASP ASVS Level 1. Use when the user asks to "implement the backend", "implement use case UC-xxx", "build the REST API", "create the OpenAPI spec", or "write the backend code".
---

# Backend Implementation (API-first)

Implement backend functionality for the musicbandapp in strict phases. **Do not start implementation before the OpenAPI spec is approved by the user.**

## Tech stack (fixed)

- Java 25, Spring Boot 4.x, Maven (`./mvnw` from the repository root, module `backend`)
- PostgreSQL, Spring `JdbcClient` (no JPA, no Spring Data)
- Liquibase for schema migrations
- `openapi-generator-maven-plugin` (already configured in `../../../backend/pom.xml`, spec at `api/openapi.yaml`)
- JUnit 5, Mockito, **AssertJ** (only assertion library), Testcontainers
- Taikai architecture tests (provided by the user), PIT mutation testing (configured by the user)

## Inputs

| Source | Used for |
|---|---|
| `../../../docs/srs` | Use cases, functional and non-functional requirements (IDs to reference) |
| `../../../docs/sdd` | Design decisions, architecture, software units, sequence diagrams |
| `../../../docs/stories` | User stories and acceptance criteria |

The STD (`../../../docs/std`) is **not** an input; its tests are covered by e2e tests. Do not add traces to STD test cases.

If the SRS/SDD is ambiguous or contradictory, ask the user before deciding.

## Phase 1 — OpenAPI specification

1. Determine the scope (use cases / stories) with the user if not given.
2. Read the relevant SRS use cases, SDD sequence diagrams and stories.
3. Create or update `api/openapi.yaml` (OpenAPI 3.1) following `references/openapi-zalando.md`.
4. Reference SRS IDs per operation (e.g. in `description`: `Implements UC-003, SRS-FR-012`).
5. Validate the spec by running `./mvnw -pl backend generate-sources` (must succeed).
6. **STOP.** Present a summary (resources, operations, status codes, schemas) and ask the user to review. Continue only after explicit approval. Spec changes later in the process also require approval.

## Phase 2 — Dependencies

Add to `../../../backend/pom.xml` only what is missing and needed (versions managed by the Spring Boot parent; do not hardcode versions that the BOM manages). See `references/dependencies.md`. Do not touch the PIT plugin configuration or Taikai dependencies/tests.

## Phase 3 — Implementation

Follow the architecture from the SDD and the Taikai rules. Default layering in `com.mydeveloperplanet.musicbandapp`:

- `controller` — implements generated interfaces from `controller.api`; maps between generated `*Dto` and domain objects; no business logic.
- `service` — business logic, transactions (`@Transactional` on service methods).
- `repository` — `JdbcClient` with named parameters only.
- `domain` — immutable records.
- Errors — a `@RestControllerAdvice` returning `ProblemDetail` (`application/problem+json`).

Rules:

- Never edit generated code (`target/generated-sources`).
- Constructor injection only; classes `final` where possible; records for value objects.
- SQL: PostgreSQL syntax, named parameters (`:name`), never string concatenation with input.
- Liquibase: `backend/src/main/resources/db/changelog/db.changelog-master.yaml` including one file per change in `db/changelog/changes/NNN-description.yaml`; one logical change per changeset, `author` + unique `id`, provide `rollback` where Liquibase cannot derive it; PostgreSQL types (`uuid`, `text`/`varchar(n)`, `timestamptz`, `numeric(p,s)`), explicit constraints (PK, FK, NOT NULL, UNIQUE, CHECK). Never modify an already-applied changeset; add a new one.
- Apply security per `references/asvs-l1.md` during implementation, not afterwards.

## Phase 4 — Tests

Follow `references/testing.md`.

- Unit tests (`*Test`, run by surefire) for controllers (mapping/error handling), services and domain logic: JUnit 5 + Mockito + AssertJ.
- Integration tests (`*IT`, run by failsafe) with Testcontainers PostgreSQL (`@ServiceConnection`) for repositories and the full HTTP contract (happy path, validation errors, not found, conflicts, problem+json shape).
- AssertJ only — no JUnit `assertEquals`/`assertTrue`, no Hamcrest.

## Phase 5 — Verification loop

Run and iterate until everything is green:

1. `./mvnw -pl backend verify` — compile, unit tests, integration tests, Taikai.
2. **Taikai failures:** fix the production/test code. **Never** modify, disable, `@Disabled`, exclude or delete Taikai tests or their rules.
3. Run PIT (`./mvnw -pl backend test-compile org.pitest:pitest-maven:mutationCoverage`, or the goal bound in the user's config). PIT runs only `*Test` classes (`*IT` are excluded). Inspect surviving mutants in `backend/target/pit-reports` and add/strengthen `*Test` classes to kill them. **Never** add exclusions, lower thresholds or alter the PIT config. Report equivalent mutants that cannot be killed, with reasoning.
4. Verify the implementation matches `api/openapi.yaml` (paths, status codes, schemas, headers).

## Phase 6 — Report

Finish with:

- Implemented operations → SRS IDs.
- Liquibase changesets added.
- Test summary (unit / integration counts), PIT mutation score.
- ASVS L1 compliance table: requirement | status (Met / N/A / Gap) | evidence or reason.
- Open issues and questions.

## Definition of done

- Spec approved by the user and implementation matches it.
- `./mvnw -pl backend verify` succeeds, Taikai tests unchanged and green.
- PIT thresholds met, surviving mutants addressed.
- No ASVS L1 gaps without explicit user acceptance.
