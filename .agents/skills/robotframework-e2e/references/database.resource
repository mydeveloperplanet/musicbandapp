*** Settings ***
Documentation    Database reset and STD data sets.
...
...              Every test starts from a known state: all application tables are emptied and
...              the data set of the test (testdata/ds-<n>-*.sql) is loaded.

Library          OperatingSystem
Library          DatabaseLibrary


*** Variables ***
${DB_HOST}         %{DB_HOST=localhost}
${DB_PORT}         %{DB_PORT={{DB_PORT}}}
# Local test database only.
${DB_NAME}         {{DB_NAME}}
${DB_USER}         {{DB_USER}}
${DB_PASSWORD}     {{DB_PASSWORD}}
${TESTDATA_DIR}    ${CURDIR}/../../testdata


*** Keywords ***
Connect To Test Database
    [Documentation]    Connects to the database of the running landscape.
    Connect To Database    psycopg2    db_name=${DB_NAME}    db_user=${DB_USER}
    ...    db_password=${DB_PASSWORD}    db_host=${DB_HOST}    db_port=${DB_PORT}

Disconnect From Test Database
    [Documentation]    Closes every database connection.
    Disconnect From All Databases

Reset Database
    [Documentation]    Truncates every application table; the Liquibase tables are kept.
    Execute Sql Script    ${TESTDATA_DIR}/reset.sql    split=False

Load Data Set
    [Documentation]    Resets the database and loads the STD data set, for example DS-1.
    [Arguments]    ${data_set}
    ${number}=    Evaluate    $data_set.lower().removeprefix('ds-')
    ${files}=    List Files In Directory    ${TESTDATA_DIR}    ds-${number}-*.sql    absolute=True
    Length Should Be    ${files}    1    Exactly one file expected for data set ${data_set}
    Reset Database
    Execute Sql Script    ${files}[0]
