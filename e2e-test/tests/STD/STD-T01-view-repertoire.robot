*** Settings ***
Documentation     STD.T01 - View repertoire
...
...               Verify that the song list shows the repertoire, in the right order, and a
...               message when there are no songs.
...
...               Test design technique: Use Case Test (checklist); Data Combination Test
...               (equivalence classes + boundary value analysis).
...               Requirements: SRS.UC02_001, SRS.UC02_002, SRS.UC02_003, SRS.UC02_004, SRS.EI_001.
Metadata          STD    STD.T01

Resource          ../resources/common.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Teardown     End Test

Test Tags         STD.T01


*** Test Cases ***
STD.T01-TC01 Empty repertoire
    [Tags]    STD.T01-TC01
    [Setup]    Start Test With Data Set    DS-0
    # 1. Open the Music Band App in a desktop browser.
    Get Text    ${APP_TITLE}    ==    ${MSG_APP_TITLE}
    # 2. Look at the song list.
    Get Text    ${SONG_LIST_EMPTY}    ==    ${MSG_SONGS_EMPTY}
    Song Count Should Be    0

STD.T01-TC02 One song
    [Tags]    STD.T01-TC02
    [Setup]    Start Test With Data Set    DS-0
    # 1. Add song Bruno Mars / Treasure / 2:58 without labels.
    Add Song    Bruno Mars    Treasure    2:58
    # 2. Open the song list.
    Open Song List
    Song Count Should Be    1
    Song Should Be Listed    Bruno Mars    Treasure    2:58
    Get Element Count    ${SONG_LIST_EMPTY}    ==    0

STD.T01-TC03 Standard repertoire
    [Tags]    STD.T01-TC03
    [Setup]    Start Test With Data Set    DS-1
    # 1. Open the song list.
    Song Order Should Be
    ...    I Will Survive (Gloria Gaynor)
    ...    I Will Survive (The Hermes House Band)
    ...    le freak (Chic)
    ...    Treasure (Bruno Mars)
    ...    Uptown Funk (Bruno Mars)
    # 2. Check every row.
    Song Should Be Listed    Gloria Gaynor    I Will Survive    3:15
    Song Should Be Listed    The Hermes House Band    I Will Survive    3:45
    Song Should Be Listed    Chic    le freak    3:30
    Song Should Be Listed    Bruno Mars    Treasure    2:58
    Song Should Be Listed    Bruno Mars    Uptown Funk    4:30
    # 3. Check the labels of Uptown Funk and of I Will Survive (The Hermes House Band).
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    funk
    Song Labels Should Be    The Hermes House Band    I Will Survive    Disco    Toegift
    # 4. Check the labels of Treasure.
    Song Labels Should Be    Bruno Mars    Treasure
