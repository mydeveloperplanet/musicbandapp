*** Settings ***
Documentation     STD.T04 - Song uniqueness
...
...               Verify that a song is unique on artist and title, ignoring upper/lower case and
...               surrounding spaces, both when adding and when editing a song.
...
...               Test design technique: Semantic Test (modified condition/decision coverage).
...               Requirements: SRS.UC01_004, SRS.UC03_004.
Metadata          STD    STD.T04

Resource          ../resources/common.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Teardown     End Test

Test Tags         STD.T04


*** Test Cases ***
STD.T04-TC01 Add duplicate, case difference
    [Tags]    STD.T04-TC01
    [Setup]    Start Test With Data Set    DS-2
    # 1. Add BRUNO MARS / uptown funk / 4:35, save.
    Open Add Song Form
    Fill Song Form    BRUNO MARS    uptown funk    4:35
    Save Song Form
    Form Error Should Contain    ${MSG_SONG_DUPLICATE}
    Cancel Song Form
    Song Count Should Be    4
    Song Should Be Listed    Bruno Mars    Uptown Funk    4:30

STD.T04-TC02 Add duplicate, surrounding spaces
    [Tags]    STD.T04-TC02
    [Setup]    Start Test With Data Set    DS-2
    # 1. Add "    Bruno Mars " / "Treasure    " / 2:58, save.
    Open Add Song Form
    Fill Song Form    ${SPACE * 2}Bruno Mars${SPACE}    Treasure${SPACE * 2}    2:58
    Save Song Form
    Form Error Should Contain    ${MSG_SONG_DUPLICATE}
    Cancel Song Form
    Song Count Should Be    4
    Song Should Be Listed    Bruno Mars    Treasure    2:58

STD.T04-TC03 Add same title, other artist
    [Tags]    STD.T04-TC03
    [Setup]    Start Test With Data Set    DS-2
    # 1. Add The Hermes House Band / I Will Survive / 3:45, save.
    Add Song    The Hermes House Band    I Will Survive    3:45
    Song Order Should Be
    ...    I Will Survive (Gloria Gaynor)
    ...    I Will Survive (The Hermes House Band)
    ...    le freak (Chic)
    ...    Treasure (Bruno Mars)
    ...    Uptown Funk (Bruno Mars)

STD.T04-TC04 Add same artist, other title
    [Tags]    STD.T04-TC04
    [Setup]    Start Test With Data Set    DS-2
    # 1. Add Bruno Mars / Locked out of Heaven / 3:53, save.
    Add Song    Bruno Mars    Locked out of Heaven    3:53
    Song Should Be Listed    Bruno Mars    Locked out of Heaven    3:53

STD.T04-TC05 Edit into duplicate of another song
    [Tags]    STD.T04-TC05
    [Setup]    Start Test With Data Set    DS-1
    # 1. Edit I Will Survive (The Hermes House Band): artist " gloria gaynor ",
    # title I Will Survive, save.
    Open Song For Edit    The Hermes House Band    I Will Survive
    Fill Song Form    ${SPACE}gloria gaynor${SPACE}    I Will Survive    3:45
    Save Song Form
    Form Error Should Contain    ${MSG_SONG_DUPLICATE}
    Cancel Song Form
    Song Should Be Listed    The Hermes House Band    I Will Survive    3:45

STD.T04-TC06 Edit, same title as another song
    [Tags]    STD.T04-TC06
    [Setup]    Start Test With Data Set    DS-1
    # 1. Edit I Will Survive (The Hermes House Band): keep artist and title, set length 3:50, save.
    Open Song For Edit    The Hermes House Band    I Will Survive
    Fill Song Form    The Hermes House Band    I Will Survive    3:50
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    The Hermes House Band    I Will Survive    3:50

STD.T04-TC07 Edit own artist and title in other case
    [Tags]    STD.T04-TC07
    [Setup]    Start Test With Data Set    DS-1
    # 1. Edit I Will Survive (Gloria Gaynor): title I WILL SURVIVE, save.
    Open Song For Edit    Gloria Gaynor    I Will Survive
    Fill Song Form    Gloria Gaynor    I WILL SURVIVE    3:15
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    Gloria Gaynor    I WILL SURVIVE    3:15

STD.T04-TC08 Edit, artist of another song, other title
    [Tags]    STD.T04-TC08
    [Setup]    Start Test With Data Set    DS-1
    # 1. Edit Treasure (Bruno Mars): keep artist Bruno Mars (also the artist of Uptown Funk)
    # and title, set length 3:00, save.
    Open Song For Edit    Bruno Mars    Treasure
    Fill Song Form    Bruno Mars    Treasure    3:00
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    Bruno Mars    Treasure    3:00
