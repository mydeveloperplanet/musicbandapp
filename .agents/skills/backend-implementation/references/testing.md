# Testing rules

## General

- JUnit 5, Mockito, **AssertJ only** (`org.assertj.core.api.Assertions.*`). No JUnit assertions, no Hamcrest.
- Naming: `<ClassUnderTest>Test` for unit tests and mock-based slices (`@WebMvcTest` with `@MockitoBean`), run by surefire. `<ClassUnderTest>IT` for every test that needs PostgreSQL/Testcontainers (`@JdbcTest`, `@SpringBootTest`), run by failsafe in `verify`. Unless the Taikai rules dictate otherwise; Taikai wins — never change the Taikai rules to fit the naming.
- PIT excludes `*IT` classes, so mutants must be killed by `*Test` classes. Code that only `*IT` tests can meaningfully verify (the `JdbcClient` repositories) is excluded from mutation by the user's PIT config; do not mock `JdbcClient` to chase those mutants.
- Test method names describe behavior: `shouldReturn404WhenBandDoesNotExist`.
- Given / when / then structure. One behavior per test. Use `@ParameterizedTest` for boundary values.
- Tests must kill mutants: assert exact values, all relevant fields, boundaries (`<` vs `<=`), and that collaborators are (not) called (`verify`, `verifyNoInteractions`).
- No `Thread.sleep`; no dependency on test ordering.

## AssertJ idioms

```java
assertThat(band.name()).isEqualTo("Queen");
assertThat(bands).extracting(Band::name).containsExactly("Queen", "Rush");
assertThat(result).usingRecursiveComparison().ignoringFields("id").isEqualTo(expected);
assertThatThrownBy(() -> service.get(id))
    .isInstanceOf(BandNotFoundException.class)
    .hasMessageContaining(id.toString());
assertThat(optional).isEmpty();
```

## Unit tests

- Services: mock repositories with Mockito (`@ExtendWith(MockitoExtension.class)`), cover all branches and exceptions.
- Controllers: `@WebMvcTest` with `MockMvcTester` (AssertJ-based) and `@MockitoBean` services; verify status, headers (`Location`), JSON body (snake_case), validation errors and problem+json.
- Domain records: validation/invariants in compact constructors.

## Integration tests (Testcontainers)

Shared container configuration:

```java
@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

    @Bean
    @ServiceConnection
    PostgreSQLContainer postgresContainer() {
        return new PostgreSQLContainer(DockerImageName.parse("postgres:latest"));
    }
}
```

Pin the image tag to the production PostgreSQL version when known.

- Repositories: `@JdbcTest` + `@AutoConfigureTestDatabase(replace = NONE)` + `@Import(TestcontainersConfiguration.class)` (and the repository class). Liquibase applies the real schema. Test constraints (unique, FK, not null) as well.
- API contract: `@SpringBootTest(webEnvironment = RANDOM_PORT)` + `@Import(TestcontainersConfiguration.class)` using `RestTestClient` or `@AutoConfigureMockMvc` + `MockMvcTester`. Cover every operation in `api/openapi.yaml`: success, 400 validation, 404, 409, problem+json shape, security (401/403) when applicable.
- Isolate data per test: clean tables in `@BeforeEach` (e.g. `TRUNCATE ... CASCADE` via `JdbcClient`) or `@Transactional` tests where appropriate.
- Reuse one container per JVM (Spring test context caching) — keep the test configuration identical across ITs.
