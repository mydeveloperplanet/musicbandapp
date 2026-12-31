*** Settings ***
Documentation    STD.T07 - Failure handling
...
...              Verify that the band member is informed when loading or storing fails because the
...              backend or the database is unavailable, and that no data is lost.
...
...              Test design technique: Semantic Test (right paths / fault paths).
...              Requirements: SRS.OR_002.
Metadata         STD    STD.T07

Resource         ../resources/common.resource

Test Tags        STD.T07


*** Test Cases ***
STD.T07-TC01 Load with backend unavailable
    [Tags]    STD.T07-TC01
    Manual Test    Stops and starts the backend service of the Docker Compose landscape.

STD.T07-TC02 Load with database unavailable
    [Tags]    STD.T07-TC02
    Manual Test    Stops and starts the database service of the Docker Compose landscape.

STD.T07-TC03 Store with backend unavailable
    [Tags]    STD.T07-TC03
    Manual Test    Stops and starts the backend service of the Docker Compose landscape.

STD.T07-TC04 Store with database unavailable
    [Tags]    STD.T07-TC04
    Manual Test    Stops and starts the database service of the Docker Compose landscape.
