### 4.2.9 STD.T09 - Inspection checklist

#### Test analysis

<u>Requirements:</u> all SRS requirements with test method Inspection: SRS.DC_001, SRS.DC_002, SRS.DC_003, SRS.DC_004, SRS.DC_005, SRS.DC_006, SRS.OR_001

<u>Technique:</u> Checklist — <u>Coverage type:</u> Checklist

Each item is inspected directly (code, configuration, documentation); there are no dependencies
between items, so the order is irrelevant. Coverage degree = inspected items / total items.

#### Prerequisites

Access to the repository, configuration files and documentation of the version under test.

#### Checklist

| # | Req ID | Short description | What to inspect | Pass | Fail | Remarks |
|---|---|---|---|---|---|---|
| 1 | SRS.DC_001 | Backend in Java 25 | Backend `pom.xml`: Java version / compiler release is 25; backend sources are `.java`. | ☐ | ☐ | |
| 2 | SRS.DC_002 | Spring Boot MVC backend | Backend `pom.xml` contains `spring-boot-starter-web` (Spring MVC) and no `spring-boot-starter-webflux`. | ☐ | ☐ | |
| 3 | SRS.DC_003 | Vue + Quasar frontend | Frontend `package.json` contains `vue` and `quasar` as dependencies. | ☐ | ☐ | |
| 4 | SRS.DC_004 | PostgreSQL database | Docker Compose file uses a PostgreSQL image; datasource URL starts with `jdbc:postgresql:`. | ☐ | ☐ | |
| 5 | SRS.DC_005 | Spring JDBC access | Backend `pom.xml` contains `spring-boot-starter-jdbc`; repositories use Spring JDBC (`JdbcClient`/`JdbcTemplate`); no JPA/Hibernate dependency. | ☐ | ☐ | |
| 6 | SRS.DC_006 | Liquibase migrations | Backend `pom.xml` contains `liquibase-core`; schema is defined only in Liquibase changelogs. | ☐ | ☐ | |
| 7 | SRS.OR_001 | One band per installation | Liquibase changelogs and API contain no band/tenant entity or band identifier; one database per installation in the Docker Compose file. | ☐ | ☐ | |

#### Evaluation criteria

The test passes when every item is ticked Pass.
