*** Settings ***
Documentation     STD.T03 - Song input validation
...
...               Verify that the song form accepts the boundary values and rejects every invalid
...               input, both when adding and when editing a song.
...
...               Test design technique: Syntactic Test (checklist + boundary value analysis;
...               right paths / fault paths).
...               Requirements: SRS.UC01_001, SRS.UC01_003, SRS.UC03_003.
Metadata          STD    STD.T03

Resource          ../resources/common.resource
Resource          ../resources/labels.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Setup        Start Test With Data Set    DS-1
Test Teardown     End Test

Test Tags         STD.T03


*** Test Cases ***
STD.T03-TC01 Boundary values accepted
    [Tags]    STD.T03-TC01
    ${artist}=    Evaluate    'A' * ${MAX_ARTIST}
    ${title}=    Evaluate    'T' * ${MAX_TITLE}
    # 1. Add a song with artist "A"×<MAX_ARTIST>, title "T"×<MAX_TITLE>, length <MIN_LENGTH>, save.
    Add Song    ${artist}    ${title}    ${MIN_LENGTH}
    Song Should Be Listed    ${artist}    ${title}    ${MIN_LENGTH}
    # 2. Edit this song, set length to <MAX_LENGTH>, save.
    Open Song For Edit    ${artist}    ${title}
    Fill Song Form    ${artist}    ${title}    ${MAX_LENGTH}
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    ${artist}    ${title}    ${MAX_LENGTH}

STD.T03-TC02 Artist empty, then corrected
    [Tags]    STD.T03-TC02
    # 1. Add a song with artist empty, title Fame, length 3:30, save.
    Open Add Song Form
    Fill Song Form    ${EMPTY}    Fame    3:30
    Save Song Form
    Field Error Should Be    artist    ${MSG_ARTIST_REQUIRED}
    # 2. Enter artist Irene Cara, save.
    Fill Text    ${SONG_ARTIST_INPUT}    Irene Cara
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    Irene Cara    Fame    3:30

STD.T03-TC03 Artist only spaces
    [Tags]    STD.T03-TC03
    # 1. Add a song with artist "    " (3 spaces), title Last Dance, length 3:20, save.
    Add Invalid Song    ${SPACE * 3}    Last Dance    3:20
    Field Error Should Be    artist    ${MSG_ARTIST_REQUIRED}
    Song Should Be Rejected    ${SPACE * 3}    Last Dance

STD.T03-TC04 Artist too long
    [Tags]    STD.T03-TC04
    ${artist}=    Evaluate    'A' * (${MAX_ARTIST} + 1)
    # 1. Add a song with artist "A"×(<MAX_ARTIST>+1), title Last Dance, length 3:20, save.
    Add Invalid Song    ${artist}    Last Dance    3:20
    Field Error Should Be    artist    ${MSG_MAX_255}
    Song Should Be Rejected    ${artist}    Last Dance

STD.T03-TC05 Title empty
    [Tags]    STD.T03-TC05
    # 1. Add a song with artist Donna Summer, title empty, length 3:20, save.
    Add Invalid Song    Donna Summer    ${EMPTY}    3:20
    Field Error Should Be    title    ${MSG_TITLE_REQUIRED}
    Song Should Be Rejected    Donna Summer    ${EMPTY}

STD.T03-TC06 Title too long
    [Tags]    STD.T03-TC06
    ${title}=    Evaluate    'T' * (${MAX_TITLE} + 1)
    # 1. Add a song with artist Donna Summer, title "T"×(<MAX_TITLE>+1), length 3:20, save.
    Add Invalid Song    Donna Summer    ${title}    3:20
    Field Error Should Be    title    ${MSG_MAX_255}
    Song Should Be Rejected    Donna Summer    ${title}

STD.T03-TC07 Length empty
    [Tags]    STD.T03-TC07
    # 1. Add a song with artist Donna Summer, title Last Dance, length empty, save.
    Add Invalid Song    Donna Summer    Last Dance    ${EMPTY}
    Field Error Should Be    length    ${MSG_LENGTH_REQUIRED}
    Song Should Be Rejected    Donna Summer    Last Dance

STD.T03-TC08 Length wrong format
    [Tags]    STD.T03-TC08
    # 1. Add a song with artist Donna Summer, title Last Dance, length <BAD_LENGTH_FORMAT>, save.
    Add Invalid Song    Donna Summer    Last Dance    ${BAD_LENGTH_FORMAT}
    Field Error Should Be    length    ${MSG_LENGTH_FORMAT}
    Song Should Be Rejected    Donna Summer    Last Dance

STD.T03-TC09 Length below minimum
    [Tags]    STD.T03-TC09
    # 1. Add a song with artist Donna Summer, title Last Dance, length <BELOW_MIN_LENGTH>, save.
    Add Invalid Song    Donna Summer    Last Dance    ${BELOW_MIN_LENGTH}
    Field Error Should Be    length    ${MSG_LENGTH_POSITIVE}
    Song Should Be Rejected    Donna Summer    Last Dance

STD.T03-TC10 Length above maximum
    [Tags]    STD.T03-TC10
    # 1. Add a song with artist Donna Summer, title Last Dance, length <ABOVE_MAX_LENGTH>, save.
    Add Invalid Song    Donna Summer    Last Dance    ${ABOVE_MAX_LENGTH}
    Field Error Should Be    length    ${MSG_LENGTH_MAX}
    Song Should Be Rejected    Donna Summer    Last Dance

STD.T03-TC11 Label deleted while adding
    [Tags]    STD.T03-TC11
    # 1. Add a song Donna Summer / Last Dance / 3:20 and select label Medley; do not save yet.
    Open Add Song Form
    Fill Song Form    Donna Summer    Last Dance    3:20
    Toggle Song Labels    Medley
    Selected Labels Should Be    Medley
    # 2. Delete label Medley through the REST API.
    Delete Label Through Api    Medley
    # 3. Save the song.
    Save Song Form
    Form Error Should Contain    ${MSG_LABEL_NOT_EXISTING}
    Song Should Be Rejected    Donna Summer    Last Dance

STD.T03-TC12 Edit: artist cleared
    [Tags]    STD.T03-TC12
    # 1. Edit Treasure (Bruno Mars), clear the artist, save.
    Open Song For Edit    Bruno Mars    Treasure
    Fill Text    ${SONG_ARTIST_INPUT}    ${EMPTY}
    Save Song Form
    Field Error Should Be    artist    ${MSG_ARTIST_REQUIRED}
    Song Edit Should Be Rejected

STD.T03-TC13 Edit: length wrong format
    [Tags]    STD.T03-TC13
    # 1. Edit Treasure (Bruno Mars), set length to <BAD_LENGTH_FORMAT>, save.
    Open Song For Edit    Bruno Mars    Treasure
    Fill Text    ${SONG_LENGTH_INPUT}    ${BAD_LENGTH_FORMAT}
    Save Song Form
    Field Error Should Be    length    ${MSG_LENGTH_FORMAT}
    Song Edit Should Be Rejected

STD.T03-TC14 Edit: label deleted while editing
    [Tags]    STD.T03-TC14
    # 1. Create label Live via Manage labels.
    Open Labels Page
    Create Label    Live
    Label Should Be Listed    Live
    # 2. Edit Treasure (Bruno Mars), select label Live; do not save yet.
    Open Song List
    Open Song For Edit    Bruno Mars    Treasure
    Toggle Song Labels    Live
    Selected Labels Should Be    Live
    # 3. Delete label Live through the REST API.
    Delete Label Through Api    Live
    # 4. Save the song.
    Save Song Form
    Form Error Should Contain    ${MSG_LABEL_NOT_EXISTING}
    Song Edit Should Be Rejected
    Song Labels Should Be    Bruno Mars    Treasure


*** Keywords ***
Add Invalid Song
    [Documentation]    Opens the add song form, enters the values and saves.
    [Arguments]    ${artist}    ${title}    ${length}
    Open Add Song Form
    Fill Song Form    ${artist}    ${title}    ${length}
    Save Song Form

Song Should Be Rejected
    [Documentation]    The form stays open, and after cancelling the song is not stored and the
    ...                song list shows DS-1 unchanged.
    [Arguments]    ${artist}    ${title}
    Wait For Elements State    ${SONG_FORM}    visible
    Cancel Song Form
    Song Should Not Be Listed    ${artist}    ${title}
    Repertoire Should Be DS-1

Song Edit Should Be Rejected
    [Documentation]    The form stays open, and after cancelling the song list shows DS-1 unchanged.
    Wait For Elements State    ${SONG_FORM}    visible
    Cancel Song Form
    Repertoire Should Be DS-1

Repertoire Should Be DS-1
    [Documentation]    The song list shows the songs of DS-1 unchanged.
    Song Order Should Be
    ...    I Will Survive (Gloria Gaynor)
    ...    I Will Survive (The Hermes House Band)
    ...    le freak (Chic)
    ...    Treasure (Bruno Mars)
    ...    Uptown Funk (Bruno Mars)
    Song Should Be Listed    Gloria Gaynor    I Will Survive    3:15
    Song Should Be Listed    The Hermes House Band    I Will Survive    3:45
    Song Should Be Listed    Chic    le freak    3:30
    Song Should Be Listed    Bruno Mars    Treasure    2:58
    Song Should Be Listed    Bruno Mars    Uptown Funk    4:30
