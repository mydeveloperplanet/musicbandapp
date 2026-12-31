*** Settings ***
Documentation     STD.T06 - Label life cycle
...
...               Follow a label through its life cycle (create, read, rename, delete), check the
...               uniqueness rule and the deletion rules, and check that the data is kept after a
...               reload and a restart.
...
...               Test design technique: Data Cycle Test (CRUD); Semantic Test (modified
...               condition/decision coverage); Decision Table Test (multiple condition coverage).
...               Requirements: SRS.UC04_001, SRS.UC04_002, SRS.UC04_003, SRS.UC04_004, SRS.UC04_005,
...               SRS.UC04_006, SRS.UC04_007, SRS.ID_001.
Metadata          STD    STD.T06

Resource          ../resources/common.resource
Resource          ../resources/labels.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Setup        Start Test With Data Set    DS-1
Test Teardown     End Test

Test Tags         STD.T06


*** Test Cases ***
STD.T06-TC01 List labels
    [Tags]    STD.T06-TC01
    # 1. Choose to manage labels.
    Open Labels Page
    Label Names Should Be    Disco    funk    Medley    Toegift

STD.T06-TC02 Create label
    [Tags]    STD.T06-TC02
    # 1. Create label Nederlandstalig, save.
    Open Labels Page
    Create Label    Nederlandstalig
    Label Names Should Be    Disco    funk    Medley    Nederlandstalig    Toegift
    # 2. Add De Dijk / Dansen op de vulkaan / 4:05 with label Nederlandstalig, save.
    Open Song List
    Open Add Song Form
    Offered Labels Should Be    Disco    funk    Medley    Nederlandstalig    Toegift
    Fill Song Form    De Dijk    Dansen op de vulkaan    4:05
    Toggle Song Labels    Nederlandstalig
    Save Song Form
    Save Should Be Confirmed
    Song Labels Should Be    De Dijk    Dansen op de vulkaan    Nederlandstalig

STD.T06-TC03 Create duplicate, case difference
    [Tags]    STD.T06-TC03
    # 1. Create label FUNK, save.
    Open Labels Page
    Create Label    FUNK
    New Label Error Should Be    ${MSG_LABEL_DUPLICATE}
    Label Names Should Be    Disco    funk    Medley    Toegift

STD.T06-TC04 Create duplicate, surrounding spaces
    [Tags]    STD.T06-TC04
    # 1. Create label "    Disco ", save.
    Open Labels Page
    Create Label    ${SPACE * 2}Disco${SPACE}
    New Label Error Should Be    ${MSG_LABEL_DUPLICATE}
    Label Names Should Be    Disco    funk    Medley    Toegift

STD.T06-TC05 Cancel create and rename
    [Tags]    STD.T06-TC05
    # 1. Choose to create a label, enter Live, cancel.
    Open Labels Page
    Enter New Label    Live
    Open Song List
    Open Labels Page
    Label Names Should Be    Disco    funk    Medley    Toegift
    # 2. Choose to rename Medley, enter Medleys, cancel.
    Start Rename Label    Medley    Medleys
    Cancel Rename Label
    Label Names Should Be    Disco    funk    Medley    Toegift

STD.T06-TC06 Rename to own name in other case
    [Tags]    STD.T06-TC06
    # 1. Rename funk to Funk, save.
    Open Labels Page
    Rename Label    funk    Funk
    Label Names Should Be    Disco    Funk    Medley    Toegift
    # 2. Open the song list.
    Open Song List
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    Funk

STD.T06-TC07 Rename to name of another label
    [Tags]    STD.T06-TC07
    # 1. Rename Toegift to " FUNK", save.
    Open Labels Page
    Rename Label    Toegift    ${SPACE}FUNK
    Rename Error Should Be    ${MSG_LABEL_DUPLICATE}
    Cancel Rename Label
    Label Names Should Be    Disco    funk    Medley    Toegift

STD.T06-TC08 Rename applies to all songs
    [Tags]    STD.T06-TC08
    # 1. Rename Toegift to Encore, save.
    Open Labels Page
    Rename Label    Toegift    Encore
    Label Names Should Be    Disco    Encore    funk    Medley
    # 2. Open the song list.
    Open Song List
    Song Labels Should Be    Chic    le freak    Encore
    Song Labels Should Be    The Hermes House Band    I Will Survive    Disco    Encore
    No Song Shows Label    Toegift

STD.T06-TC09 Deletion not confirmed
    [Tags]    STD.T06-TC09
    # 1. Choose to delete Medley.
    Open Labels Page
    Start Delete Label    Medley
    Deletion Should Be Asked To Confirm    Medley
    # 2. Do not confirm.
    Do Not Confirm Delete Label
    Label Should Be Listed    Medley
    # 3. Choose to delete Disco, do not confirm.
    Start Delete Label    Disco
    Do Not Confirm Delete Label
    Label Should Be Listed    Disco
    Open Song List
    Songs Should Still Show Disco

STD.T06-TC10 Delete label in use
    [Tags]    STD.T06-TC10
    # 1. Choose to delete Disco, confirm.
    Open Labels Page
    Delete Label    Disco
    Delete Error Should Be    Disco    ${MSG_LABEL_IN_USE}
    Label Should Be Listed    Disco
    # 2. Open the song list.
    Open Song List
    Songs Should Still Show Disco

STD.T06-TC11 Delete unused label
    [Tags]    STD.T06-TC11
    # 1. Choose to delete Medley, confirm.
    Open Labels Page
    Delete Label    Medley
    Label Names Should Be    Disco    funk    Toegift
    # 2. Choose to add a song.
    Open Song List
    Open Add Song Form
    Offered Labels Should Be    Disco    funk    Toegift
    Cancel Song Form

STD.T06-TC12 Persistence after reload
    [Tags]    STD.T06-TC12
    # 1. Create label Nederlandstalig, rename funk to Funk, delete Medley (confirm).
    Open Labels Page
    Create Label    Nederlandstalig
    Label Should Be Listed    Nederlandstalig
    Rename Label    funk    Funk
    Label Should Be Listed    Funk
    Delete Label    Medley
    Label Names Should Be    Disco    Funk    Nederlandstalig    Toegift
    # 2. Reload the browser page; open labels and song list.
    Reload
    Label Names Should Be    Disco    Funk    Nederlandstalig    Toegift
    Open Song List
    Song Labels Should Be    Gloria Gaynor    I Will Survive    Disco
    Song Labels Should Be    The Hermes House Band    I Will Survive    Disco    Toegift
    Song Labels Should Be    Chic    le freak    Toegift
    Song Labels Should Be    Bruno Mars    Treasure
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    Funk

STD.T06-TC13 Persistence after restart
    [Tags]    STD.T06-TC13
    Manual Test    Needs a restart of the Docker Compose landscape (docker compose down / up -d).


*** Keywords ***
Songs Should Still Show Disco
    [Documentation]    The songs of DS-1 with label Disco still show it.
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    funk
    Song Labels Should Be    Gloria Gaynor    I Will Survive    Disco
    Song Labels Should Be    The Hermes House Band    I Will Survive    Disco    Toegift
