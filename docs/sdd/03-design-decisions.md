# 3 Software item-wide design decisions

## 3.1 Safety, security and privacy design decisions

Not applicable: the SRS designates no safety-, security- or privacy-critical requirements (SRS 3.18).

## 3.2 Other design decisions

The contract of the REST API between SIC_001 and SIC_002 (resources, requests, responses, validation, errors, sort order and security) is defined by the OpenAPI specification (see [4.3](04-architectural-design/4.3-interface-design.md#433-if-02--rest-api)) and not repeated here.

#### SDD.DD_001 - Single-page web frontend with REST backend

The user interface will be a single-page application built with Vue and Quasar (SIC_001), running in the browser and communicating with a Spring Boot MVC backend written in Java 25 (SIC_002) through a JSON REST API (IF-02).

<u>Reference:</u> SRS.EI_001, SRS.DC_001, SRS.DC_002, SRS.DC_003

#### SDD.DD_002 - Responsive layout with Quasar

SIC_001 will use the responsive layout and grid components of Quasar, so that one frontend serves desktop, phone and tablet browsers.

<u>Reference:</u> SRS.EN_001, SRS.QF_001

#### SDD.DD_003 - Single deployable with Docker Compose

The production build of SIC_001 will be packaged as static resources inside the Spring Boot jar of SIC_002, which serves both the frontend and the API from one origin. The application and PostgreSQL (SIC_003) will run as containers with Docker Compose on the band's own server.

<u>Reference:</u> SRS.EN_002

#### SDD.DD_004 - Persistence with Spring JDBC and Liquibase

SIC_002 will access PostgreSQL through Spring JDBC (JdbcClient) in repository classes. The database schema will be managed by Liquibase changelogs applied at application startup.

<u>Reference:</u> SRS.ID_001, SRS.DC_004, SRS.DC_005, SRS.DC_006

#### SDD.DD_005 - Single-band data model

The data model will contain no band or tenant concept; one installation with one database holds the data of one band.

<u>Reference:</u> SRS.OR_001

#### SDD.DD_006 - Transactional failure handling

Every request that changes data will be processed by SIC_002 in one database transaction, so that a failure leaves the stored data unchanged. SIC_001 will inform the band member whenever a request fails or SIC_002 cannot be reached.

<u>Reference:</u> SRS.OR_002

#### SDD.DD_007 - Stateless backend, last write wins

SIC_002 will keep no session state and use a database connection pool, so concurrent band members are served independently. Concurrent changes to the same song or label are not detected: the last stored change wins.

<u>Reference:</u> SRS.PR_001
