# 3 Software item-wide design decisions

## 3.1 Safety, security and privacy design decisions

Not applicable: the SRS designates no safety-, security- or privacy-critical requirements (SRS 3.18).

## 3.2 Other design decisions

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

#### SDD.DD_005 - API-first with backend validation

The REST API will be defined first in an OpenAPI specification, which is the contract between SIC_001 and SIC_002, including the error responses. SIC_002 will validate every request; SIC_001 may validate input for user convenience but does not rely on it.

<u>Reference:</u> SRS.UC01_003, SRS.UC03_003

#### SDD.DD_006 - Uniqueness enforced by backend and database

SIC_002 will check case-insensitive uniqueness of songs and labels before storing, and SIC_003 will enforce it with unique constraints, so that concurrent requests cannot create duplicates.

<u>Reference:</u> SRS.UC01_004, SRS.UC03_004, SRS.UC04_003

#### SDD.DD_007 - Song saved together with its labels

A song will be created or updated together with references to its selected labels in a single request, processed by SIC_002 in one transaction. Only references to existing labels are accepted; labels are created only through the label resource (UC04).

<u>Reference:</u> SRS.UC01_001, SRS.UC01_002, SRS.UC03_001, SRS.UC03_002

#### SDD.DD_008 - Labels referenced by identity

Songs will refer to labels by identity rather than by name, so a rename applies to all songs without further changes. SIC_002 will check whether a label is in use before deleting it, and SIC_003 will protect referenced labels from deletion.

<u>Reference:</u> SRS.UC04_002, SRS.UC04_004, SRS.UC04_005, SRS.UC04_006

#### SDD.DD_009 - Sorting in the backend

SIC_002 will return songs and labels in the order required by the SRS, sorting in the database query; SIC_001 shows them in the order received.

<u>Reference:</u> SRS.UC02_001, SRS.UC02_002, SRS.UC02_003, SRS.UC04_001

#### SDD.DD_010 - No authentication

SIC_002 will not include an authentication or authorization layer; all endpoints are open to any client that can reach the server.

<u>Reference:</u> SRS.SP_001

#### SDD.DD_011 - Single-band data model

The data model will contain no band or tenant concept; one installation with one database holds the data of one band.

<u>Reference:</u> SRS.OR_001

#### SDD.DD_012 - Transactional failure handling

Every request that changes data will be processed by SIC_002 in one database transaction, so that a failure leaves the stored data unchanged. SIC_001 will inform the band member whenever a request fails or SIC_002 cannot be reached.

<u>Reference:</u> SRS.OR_002

#### SDD.DD_013 - Stateless backend, last write wins

SIC_002 will keep no session state and use a database connection pool, so concurrent band members are served independently. Concurrent changes to the same song or label are not detected: the last stored change wins.

<u>Reference:</u> SRS.PR_001
