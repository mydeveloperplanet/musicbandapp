*** Settings ***
Documentation    Keywords and locators for the song list and the song form.

Library          Collections
Resource         common.resource


*** Variables ***
# Validation limits from api/openapi.yaml (components.schemas.SongInput).
${MAX_ARTIST}                255
${MAX_TITLE}                 255
# length_seconds minimum 1 and maximum 3599, shown as m:ss.
${MIN_LENGTH}                0:01
${MAX_LENGTH}                59:59
${BELOW_MIN_LENGTH}          0:00
${ABOVE_MAX_LENGTH}          60:00
${BAD_LENGTH_FORMAT}         abc

${APP_TITLE}                 css=[data-testid="app-title"]
${NAV_SONGS}                 css=[data-testid="nav-songs"]
${SONG_LIST}                 css=[data-testid="song-list"]
${SONG_LIST_EMPTY}           css=[data-testid="song-list-empty"]
${SONG_ROWS}                 css=[data-testid^="song-row-"]
${SONG_ADD_BUTTON}           css=[data-testid="song-add-button"]
${SONG_FORM}                 css=[data-testid="song-form"]
${SONG_ARTIST_INPUT}         css=[data-testid="song-artist-input"]
${SONG_TITLE_INPUT}          css=[data-testid="song-title-input"]
${SONG_LENGTH_INPUT}         css=[data-testid="song-length-input"]
${SONG_LABELS_SELECT}        css=[data-testid="song-labels-select"]
${SONG_SAVE_BUTTON}          css=[data-testid="song-save-button"]
${SONG_CANCEL_BUTTON}        css=[data-testid="song-cancel-button"]
${SONG_FORM_ERROR}           css=[data-testid="song-form-error"]
${LABEL_OPTIONS}             css=[role="option"]
${SELECTED_LABEL_OPTIONS}    css=[role="option"][aria-selected="true"]

# Texts from frontend/src/i18n/en-US.
${MSG_APP_TITLE}             Music Band App
${MSG_SONGS_EMPTY}           No songs added yet
${MSG_SONG_SAVED}            Song saved
${MSG_SONG_DUPLICATE}        This song already exists
${MSG_ARTIST_REQUIRED}       Artist is required
${MSG_TITLE_REQUIRED}        Title is required
${MSG_LENGTH_REQUIRED}       Length is required
${MSG_LENGTH_FORMAT}         Length must be in format m:ss
${MSG_LENGTH_POSITIVE}       Length must be more than 0:00
${MSG_LENGTH_MAX}            Length must be at most 59:59
${MSG_MAX_255}               Maximum 255 characters
# Message of the backend for a label that no longer exists (SongService).
${MSG_LABEL_NOT_EXISTING}    contains a label that does not exist


*** Keywords ***
Open Song List
    [Documentation]    Navigates to the song list through the menu.
    Click    ${NAV_SONGS}
    Wait For Elements State    ${SONG_ADD_BUTTON}    visible

Open Add Song Form
    [Documentation]    Opens the form to add a song.
    Click    ${SONG_ADD_BUTTON}
    Wait For Elements State    ${SONG_FORM}    visible

Open Song For Edit
    [Documentation]    Opens the edit form of the song with the given artist and title.
    [Arguments]    ${artist}    ${title}
    ${row}=    Song Row    ${artist}    ${title}
    Click    ${row}
    Wait For Elements State    ${SONG_FORM}    visible
    Get Property    ${SONG_TITLE_INPUT}    value    !=    ${EMPTY}

Fill Song Form
    [Documentation]    Fills artist, title and length; an empty value clears the field.
    [Arguments]    ${artist}    ${title}    ${length}
    Fill Text    ${SONG_ARTIST_INPUT}    ${artist}
    Fill Text    ${SONG_TITLE_INPUT}    ${title}
    Fill Text    ${SONG_LENGTH_INPUT}    ${length}

Toggle Song Labels
    [Documentation]    Selects each given label in the form, or deselects it when it is
    ...                already selected.
    [Arguments]    @{labels}
    IF    not $labels    RETURN
    Open Label Options
    FOR    ${label}    IN    @{labels}
        Click    css=[role="option"] >> text="${label}"
    END
    Close Label Options

Save Song Form
    [Documentation]    Saves the song form.
    Click    ${SONG_SAVE_BUTTON}

Cancel Song Form
    [Documentation]    Cancels the song form and waits for the song list.
    Click    ${SONG_CANCEL_BUTTON}
    Wait For Elements State    ${SONG_ADD_BUTTON}    visible

Save Should Be Confirmed
    [Documentation]    The system confirms the save and shows the song list.
    Wait For Elements State    text="${MSG_SONG_SAVED}"    visible
    Wait For Elements State    ${SONG_ADD_BUTTON}    visible

Add Song
    [Documentation]    Adds a song with the given labels and checks that the save is confirmed.
    [Arguments]    ${artist}    ${title}    ${length}    @{labels}
    Open Add Song Form
    Fill Song Form    ${artist}    ${title}    ${length}
    Toggle Song Labels    @{labels}
    Save Song Form
    Save Should Be Confirmed

Song Row
    [Documentation]    Returns the locator of the song row with the given artist and title.
    [Arguments]    ${artist}    ${title}
    VAR    ${title_part}=    [data-testid="song-title"]:text-is("${title}")
    VAR    ${artist_part}=    [data-testid="song-artist"]:text-is("${artist}")
    RETURN    css=[data-testid^="song-row-"]:has(${title_part}):has(${artist_part})

Song Should Be Listed
    [Documentation]    The song is listed once, with the given length.
    [Arguments]    ${artist}    ${title}    ${length}
    ${row}=    Song Row    ${artist}    ${title}
    Get Element Count    ${row}    ==    1
    Get Text    ${row} >> [data-testid="song-length"]    ==    ${length}

Song Should Not Be Listed
    [Documentation]    No song with the given artist and title is listed.
    [Arguments]    ${artist}    ${title}
    ${row}=    Song Row    ${artist}    ${title}
    Get Element Count    ${row}    ==    0

Song Labels Should Be
    [Documentation]    The song shows exactly the given labels, in this order.
    [Arguments]    ${artist}    ${title}    @{labels}
    ${row}=    Song Row    ${artist}    ${title}
    ${count}=    Get Length    ${labels}
    Get Element Count    ${row} >> [data-testid^="song-label-"]    ==    ${count}
    ${actual}=    Get Texts    ${row} >> [data-testid^="song-label-"]
    Lists Should Be Equal    ${actual}    ${labels}

Song Count Should Be
    [Documentation]    Exactly the given number of songs is listed.
    [Arguments]    ${count}
    Get Element Count    ${SONG_ROWS}    ==    ${count}

Song Order Should Be
    [Documentation]    The song list shows exactly these songs, in this order. Each song is
    ...                given as "Title (Artist)", as in the STD.
    [Arguments]    @{songs}
    ${count}=    Get Length    ${songs}
    Song Count Should Be    ${count}
    ${titles}=    Get Texts    ${SONG_ROWS} >> [data-testid="song-title"]
    ${artists}=    Get Texts    ${SONG_ROWS} >> [data-testid="song-artist"]
    VAR    @{actual}=    @{EMPTY}
    FOR    ${title}    ${artist}    IN ZIP    ${titles}    ${artists}
        Append To List    ${actual}    ${title} (${artist})
    END
    Lists Should Be Equal    ${actual}    ${songs}

No Song Shows Label
    [Documentation]    No song in the list shows the given label.
    [Arguments]    ${label}
    Get Element Count    ${SONG_ROWS} >> [data-testid^="song-label-"]:text-is("${label}")    ==    0

Song Form Should Contain
    [Documentation]    The song form shows the given artist, title and length.
    [Arguments]    ${artist}    ${title}    ${length}
    Get Property    ${SONG_ARTIST_INPUT}    value    ==    ${artist}
    Get Property    ${SONG_TITLE_INPUT}    value    ==    ${title}
    Get Property    ${SONG_LENGTH_INPUT}    value    ==    ${length}

Selected Labels Should Be
    [Documentation]    The song form has exactly the given labels selected.
    [Arguments]    @{labels}
    Open Label Options
    ${actual}=    Get Texts    ${SELECTED_LABEL_OPTIONS}
    Close Label Options
    Lists Should Be Equal    ${actual}    ${labels}

Offered Labels Should Be
    [Documentation]    The song form offers exactly the given labels, in this order.
    [Arguments]    @{labels}
    Open Label Options
    ${count}=    Get Length    ${labels}
    Get Element Count    ${LABEL_OPTIONS}    ==    ${count}
    ${actual}=    Get Texts    ${LABEL_OPTIONS}
    Close Label Options
    Lists Should Be Equal    ${actual}    ${labels}

Field Error Should Be
    [Documentation]    The given field of the song form (artist, title or length) shows the
    ...                given validation message.
    [Arguments]    ${field}    ${message}
    Get Text    css=.q-field:has([data-testid="song-${field}-input"]) [role="alert"]    ==    ${message}

Form Error Should Contain
    [Documentation]    The song form shows a form level error containing the given text.
    [Arguments]    ${text}
    Get Text    ${SONG_FORM_ERROR}    *=    ${text}

Delete Label Through Api
    [Documentation]    Deletes the label with the given name through the REST API.
    [Arguments]    ${name}
    ${response}=    Http    /api/labels
    ${ids}=    Evaluate    [l['id'] for l in $response['body']['items'] if l['name'] == $name]
    Length Should Be    ${ids}    1
    ${response}=    Http    /api/labels/${ids}[0]    DELETE
    Should Be Equal As Integers    ${response}[status]    204

Open Label Options
    [Documentation]    Opens the label options of the song form.
    Click    ${SONG_LABELS_SELECT}
    Wait For Elements State    ${LABEL_OPTIONS} >> nth=0    visible

Close Label Options
    [Documentation]    Closes the label options of the song form.
    Keyboard Key    press    Escape
    Wait For Elements State    ${LABEL_OPTIONS}    detached
