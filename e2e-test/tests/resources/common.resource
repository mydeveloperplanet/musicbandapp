*** Settings ***
Documentation    Browser lifecycle and test setup for the running landscape.
...
...              The landscape must already be running (run-e2e-tests.sh starts it).

Library          Collections
Library          Browser    timeout=15s    retry_assertions_for=10s
Resource         database.resource


*** Variables ***
${BASE_URL}    %{APP_BASE_URL=http://localhost:8088}
${BROWSER}     chromium
${HEADLESS}    ${True}
${LOCALE}      en-US


*** Keywords ***
Open Browser Session
    [Documentation]    Suite setup: launch the browser once for the whole suite and connect
    ...                to the database.
    Connect To Test Database
    New Browser    ${BROWSER}    headless=${HEADLESS}

Close Browser Session
    [Documentation]    Suite teardown.
    Close Browser    ALL
    Disconnect From Test Database

Start Test With Data Set
    [Documentation]    Test setup: reset the database, load the STD data set (for example
    ...                DS-1) and open the application in a fresh browser context.
    [Arguments]    ${data_set}    ${path}=/
    Load Data Set    ${data_set}
    New Context    locale=${LOCALE}
    New Page    ${BASE_URL}${path}

End Test
    [Documentation]    Test teardown: screenshot on failure, then close the context.
    IF    '${TEST_STATUS}' == 'FAIL'    Take Screenshot
    Close Context    ALL

Manual Test
    [Documentation]    Marks a test that is executed by hand. Give the reason, which is also
    ...                recorded in tests/manual-test-cases.md.
    [Arguments]    ${reason}
    Set Tags    manual
    Skip    Executed by hand: ${reason}

Get Texts
    [Documentation]    Returns the trimmed texts of all elements matching the locator.
    [Arguments]    ${locator}
    ${elements}=    Get Elements    ${locator}
    VAR    @{texts}=    @{EMPTY}
    FOR    ${element}    IN    @{elements}
        ${text}=    Get Text    ${element}
        Append To List    ${texts}    ${text.strip()}
    END
    RETURN    ${texts}
