*** Settings ***
Documentation    Keywords and locators for the labels page.

Library          Collections
Resource         common.resource


*** Variables ***
${NAV_LABELS}                     css=[data-testid="nav-labels"]
${LABEL_NAMES}                    css=[data-testid="label-name"]
${LABEL_NEW_INPUT}                css=[data-testid="label-new-input"]
${LABEL_ADD_BUTTON}               css=[data-testid="label-add-button"]
${LABEL_RENAME_INPUT}             css=[data-testid="label-rename-input"]
${LABEL_RENAME_SAVE_BUTTON}       css=[data-testid="label-rename-save-button"]
${LABEL_RENAME_CANCEL_BUTTON}     css=[data-testid="label-rename-cancel-button"]
${LABEL_DELETE_CONFIRM_BUTTON}    css=[data-testid="label-delete-confirm-button"]
${LABEL_DELETE_CANCEL_BUTTON}     css=[data-testid="label-delete-cancel-button"]
# Quasar renders the validation message next to the input, inside the same field.
${LABEL_NEW_ERROR}                css=.q-field:has([data-testid="label-new-input"]) [role="alert"]
${LABEL_RENAME_ERROR}             css=.q-field:has([data-testid="label-rename-input"]) [role="alert"]

# Texts from frontend/src/i18n/en-US.
${MSG_LABEL_DUPLICATE}            This label already exists
${MSG_LABEL_IN_USE}               This label is used by a song and cannot be deleted


*** Keywords ***
Open Labels Page
    [Documentation]    Navigates to the labels page through the menu.
    Click    ${NAV_LABELS}
    Wait For Elements State    ${LABEL_NEW_INPUT}    visible

Label Names Should Be
    [Documentation]    The labels page lists exactly these labels, in this order.
    [Arguments]    @{names}
    ${count}=    Get Length    ${names}
    Get Element Count    ${LABEL_NAMES}    ==    ${count}
    ${actual}=    Get Texts    ${LABEL_NAMES}
    Lists Should Be Equal    ${actual}    ${names}

Label Should Be Listed
    [Documentation]    The label with exactly this name is listed.
    [Arguments]    ${name}
    ${row}=    Label Row    ${name}
    Get Element Count    ${row}    ==    1

Label Row
    [Documentation]    Returns the locator of the row of the label with exactly this name.
    [Arguments]    ${name}
    RETURN    css=[data-testid^="label-row-"]:has([data-testid="label-name"]:text-is("${name}"))

Enter New Label
    [Documentation]    Enters a name for a new label without saving it.
    [Arguments]    ${name}
    Fill Text    ${LABEL_NEW_INPUT}    ${name}

Create Label
    [Documentation]    Enters a name for a new label and saves it.
    [Arguments]    ${name}
    Enter New Label    ${name}
    Click    ${LABEL_ADD_BUTTON}

Start Rename Label
    [Documentation]    Opens the rename field of a label and enters the new name, without saving.
    [Arguments]    ${name}    ${new_name}
    ${row}=    Label Row    ${name}
    Click    ${row}
    Fill Text    ${LABEL_RENAME_INPUT}    ${new_name}

Rename Label
    [Documentation]    Renames a label and saves the new name.
    [Arguments]    ${name}    ${new_name}
    Start Rename Label    ${name}    ${new_name}
    Click    ${LABEL_RENAME_SAVE_BUTTON}

Cancel Rename Label
    [Documentation]    Cancels renaming a label.
    Click    ${LABEL_RENAME_CANCEL_BUTTON}
    Wait For Elements State    ${LABEL_RENAME_INPUT}    detached

Start Delete Label
    [Documentation]    Chooses to delete a label; the system asks for confirmation.
    [Arguments]    ${name}
    ${row}=    Label Row    ${name}
    Click    ${row} >> [data-testid="label-delete-button"]

Deletion Should Be Asked To Confirm
    [Documentation]    The system asks to confirm the deletion of the label.
    [Arguments]    ${name}
    ${row}=    Label Row    ${name}
    Wait For Elements State    ${row} >> ${LABEL_DELETE_CONFIRM_BUTTON}    visible

Confirm Delete Label
    [Documentation]    Confirms the deletion that was asked for.
    Click    ${LABEL_DELETE_CONFIRM_BUTTON}

Do Not Confirm Delete Label
    [Documentation]    Declines the deletion that was asked for.
    Click    ${LABEL_DELETE_CANCEL_BUTTON}
    Wait For Elements State    ${LABEL_DELETE_CANCEL_BUTTON}    detached

Delete Label
    [Documentation]    Deletes a label and confirms the deletion.
    [Arguments]    ${name}
    Start Delete Label    ${name}
    Confirm Delete Label

New Label Error Should Be
    [Documentation]    The new label field shows the given message.
    [Arguments]    ${message}
    Get Text    ${LABEL_NEW_ERROR}    ==    ${message}

Rename Error Should Be
    [Documentation]    The rename field shows the given message.
    [Arguments]    ${message}
    Get Text    ${LABEL_RENAME_ERROR}    ==    ${message}

Delete Error Should Be
    [Documentation]    The row of the label shows the given deletion error.
    [Arguments]    ${name}    ${message}
    ${row}=    Label Row    ${name}
    Get Text    ${row} >> [data-testid="label-delete-error"]    ==    ${message}
