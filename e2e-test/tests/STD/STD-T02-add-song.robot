*** Settings ***
Documentation     STD.T02 - Add song
...
...               Verify that a band member can add a song with no, one or several labels without
...               logging in, and that cancelling stores nothing.
...
...               Test design technique: Use Case Test (checklist).
...               Requirements: SRS.UC01_001, SRS.UC01_002, SRS.UC01_005, SRS.UC01_006, SRS.SP_001.
Metadata          STD    STD.T02

Resource          ../resources/common.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Setup        Start Test With Data Set    DS-1
Test Teardown     End Test

Test Tags         STD.T02


*** Test Cases ***
STD.T02-TC01 Add song without labels, without login
    [Tags]    STD.T02-TC01
    # 1. Open the Music Band App in a fresh private browser window.
    Get Url    $=    /#/
    Wait For Elements State    ${SONG_LIST}    visible
    # 2. Choose to add a song.
    Open Add Song Form
    Wait For Elements State    ${SONG_ARTIST_INPUT}    visible
    Wait For Elements State    ${SONG_TITLE_INPUT}    visible
    Wait For Elements State    ${SONG_LENGTH_INPUT}    visible
    Wait For Elements State    ${SONG_LABELS_SELECT}    visible
    # 3. Enter Kool & the Gang / Fresh / 3:20, select no labels, save.
    Fill Song Form    Kool & the Gang    Fresh    3:20
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    Kool & the Gang    Fresh    3:20
    Song Labels Should Be    Kool & the Gang    Fresh
    Song Order Should Be
    ...    Fresh (Kool & the Gang)
    ...    I Will Survive (Gloria Gaynor)
    ...    I Will Survive (The Hermes House Band)
    ...    le freak (Chic)
    ...    Treasure (Bruno Mars)
    ...    Uptown Funk (Bruno Mars)

STD.T02-TC02 Add song with several labels
    [Tags]    STD.T02-TC02
    # 1. Choose to add a song.
    Open Add Song Form
    Offered Labels Should Be    Disco    funk    Medley    Toegift
    # 2. Enter Sister Sledge / We Are Family / 3:37, select Disco and Toegift, save.
    Fill Song Form    Sister Sledge    We Are Family    3:37
    Toggle Song Labels    Disco    Toegift
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    Sister Sledge    We Are Family    3:37
    Song Labels Should Be    Sister Sledge    We Are Family    Disco    Toegift

STD.T02-TC03 Add song with one label
    [Tags]    STD.T02-TC03
    # 1. Add Pharrell Williams / Daft Punk / Nile Rodgers / Get Lucky / 4:08 with label funk, save.
    Add Song    Pharrell Williams / Daft Punk / Nile Rodgers    Get Lucky    4:08    funk
    Song Should Be Listed    Pharrell Williams / Daft Punk / Nile Rodgers    Get Lucky    4:08
    Song Labels Should Be    Pharrell Williams / Daft Punk / Nile Rodgers    Get Lucky    funk

STD.T02-TC04 Cancel after entering details
    [Tags]    STD.T02-TC04
    # 1. Choose to add a song, enter Irene Cara / Fame / 3:30.
    Open Add Song Form
    Fill Song Form    Irene Cara    Fame    3:30
    Song Form Should Contain    Irene Cara    Fame    3:30
    # 2. Cancel.
    Cancel Song Form
    Song Should Not Be Listed    Irene Cara    Fame
    Song Count Should Be    5

STD.T02-TC05 Cancel after selecting labels
    [Tags]    STD.T02-TC05
    # 1. Choose to add a song, enter Irene Cara / Fame / 3:30, select Toegift.
    Open Add Song Form
    Fill Song Form    Irene Cara    Fame    3:30
    Toggle Song Labels    Toegift
    Song Form Should Contain    Irene Cara    Fame    3:30
    Selected Labels Should Be    Toegift
    # 2. Cancel.
    Cancel Song Form
    Song Should Not Be Listed    Irene Cara    Fame
    Song Count Should Be    5
    # 3. Reload the page.
    Reload
    Song Count Should Be    5
    Song Should Not Be Listed    Irene Cara    Fame
