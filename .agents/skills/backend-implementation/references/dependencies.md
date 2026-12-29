# Dependencies

Add only when missing and needed. Versions come from the Spring Boot parent BOM; do not specify them unless the artifact is not managed. Check the current Spring Boot / Testcontainers docs (Context7) if an artifact name is in doubt.

## Liquibase

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-liquibase</artifactId>
</dependency>
```

`application.yaml`:

```yaml
spring:
  liquibase:
    change-log: classpath:db/changelog/db.changelog-master.yaml
```

## Bean validation (needed by generated interfaces)

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
```

## Testcontainers

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-testcontainers</artifactId>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.testcontainers</groupId>
  <artifactId>testcontainers-junit-jupiter</artifactId>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.testcontainers</groupId>
  <artifactId>testcontainers-postgresql</artifactId>
  <scope>test</scope>
</dependency>
```

## Failsafe (runs `*IT` integration tests in `verify`)

```xml
<plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-failsafe-plugin</artifactId>
  <executions>
    <execution>
      <goals>
        <goal>integration-test</goal>
        <goal>verify</goal>
      </goals>
    </execution>
  </executions>
</plugin>
```

Version is managed by the Spring Boot parent.

## AssertJ / Mockito / JUnit

Provided transitively by the Spring Boot test starters (`spring-boot-starter-*-test`). Do not add them separately.

## Security (only when the SRS requires authentication)

```xml
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-security-test</artifactId>
  <scope>test</scope>
</dependency>
```

## Not to touch

- PIT plugin configuration — owned by the user.
- Taikai dependency and tests — owned by the user.
- The existing `openapi-generator-maven-plugin` configuration — change only with user approval.
