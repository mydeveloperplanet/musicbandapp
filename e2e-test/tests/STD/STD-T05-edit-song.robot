*** Settings ***
Documentation     STD.T05 - Edit song
...
...               Verify that a band member can change the details and labels of a song, that
...               cancelling changes nothing, and that two band members can edit at the same time.
...
...               Test design technique: Use Case Test (checklist); Data Cycle Test (CRUD).
...               Requirements: SRS.UC03_001, SRS.UC03_002, SRS.UC03_005, SRS.UC03_006, SRS.PR_001.
Metadata          STD    STD.T05

Resource          ../resources/common.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Setup        Start Test With Data Set    DS-1
Test Teardown     End Test

Test Tags         STD.T05


*** Test Cases ***
STD.T05-TC01 Change song details
    [Tags]    STD.T05-TC01
    # 1. Choose to edit Treasure (Bruno Mars).
    Open Song For Edit    Bruno Mars    Treasure
    Song Form Should Contain    Bruno Mars    Treasure    2:58
    Selected Labels Should Be
    # 2. Change to BRUNO MARS / Treasure (Live) / 3:10, save.
    Fill Song Form    BRUNO MARS    Treasure (Live)    3:10
    Save Song Form
    Save Should Be Confirmed
    Song Should Be Listed    BRUNO MARS    Treasure (Live)    3:10

STD.T05-TC02 Add and remove a label
    [Tags]    STD.T05-TC02
    # 1. Edit I Will Survive (Gloria Gaynor).
    Open Song For Edit    Gloria Gaynor    I Will Survive
    Selected Labels Should Be    Disco
    Offered Labels Should Be    Disco    funk    Medley    Toegift
    # 2. Deselect Disco, select Toegift, save.
    Toggle Song Labels    Disco    Toegift
    Save Song Form
    Save Should Be Confirmed
    Song Labels Should Be    Gloria Gaynor    I Will Survive    Toegift
    # 3. Check Uptown Funk and I Will Survive (The Hermes House Band).
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    funk
    Song Labels Should Be    The Hermes House Band    I Will Survive    Disco    Toegift

STD.T05-TC03 Remove all labels
    [Tags]    STD.T05-TC03
    # 1. Edit le freak (Chic), deselect Toegift, save.
    Open Song For Edit    Chic    le freak
    Toggle Song Labels    Toegift
    Save Song Form
    Save Should Be Confirmed
    Song Labels Should Be    Chic    le freak
    # 2. Check I Will Survive (The Hermes House Band).
    Song Labels Should Be    The Hermes House Band    I Will Survive    Disco    Toegift

STD.T05-TC04 Cancel after changing details
    [Tags]    STD.T05-TC04
    # 1. Edit Uptown Funk, change length to 5:00 and title to Uptown, cancel.
    Open Song For Edit    Bruno Mars    Uptown Funk
    Fill Song Form    Bruno Mars    Uptown    5:00
    Cancel Song Form
    Song Should Be Listed    Bruno Mars    Uptown Funk    4:30
    Song Should Not Be Listed    Bruno Mars    Uptown

STD.T05-TC05 Cancel after changing labels
    [Tags]    STD.T05-TC05
    # 1. Edit Uptown Funk, deselect funk, select Medley, cancel.
    Open Song For Edit    Bruno Mars    Uptown Funk
    Toggle Song Labels    funk    Medley
    Cancel Song Form
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    funk
    # 2. Reload the page.
    Reload
    Song Labels Should Be    Bruno Mars    Uptown Funk    Disco    funk

STD.T05-TC06 Two band members at the same time
    [Tags]    STD.T05-TC06
    # 1. Session 1 (browser A) and session 2 (browser B) open the song list.
    ${session_1}=    Get Page Ids    ACTIVE    ACTIVE    ACTIVE
    Song Count Should Be    5
    ${session_2}=    Open Second Session
    Song Count Should Be    5
    # 2. Session 1 opens edit for Uptown Funk, session 2 opens edit for le freak.
    Switch Page    ${session_1}[0]    context=ALL
    Open Song For Edit    Bruno Mars    Uptown Funk
    Switch Page    ${session_2}    context=ALL
    Open Song For Edit    Chic    le freak
    # 3. Session 1 sets length 4:45, session 2 sets title Le Freak; both save within a few
    # seconds of each other.
    Switch Page    ${session_1}[0]    context=ALL
    Fill Song Form    Bruno Mars    Uptown Funk    4:45
    Switch Page    ${session_2}    context=ALL
    Fill Song Form    Chic    Le Freak    3:30
    Switch Page    ${session_1}[0]    context=ALL
    Save Song Form
    Switch Page    ${session_2}    context=ALL
    Save Song Form
    Save Should Be Confirmed
    Switch Page    ${session_1}[0]    context=ALL
    Save Should Be Confirmed
    # 4. Both sessions reload the song list.
    FOR    ${page}    IN    ${session_1}[0]    ${session_2}
        Switch Page    ${page}    context=ALL
        Reload
        Song Should Be Listed    Bruno Mars    Uptown Funk    4:45
        Song Should Be Listed    Chic    Le Freak    3:30
    END


*** Keywords ***
Open Second Session
    [Documentation]    Opens the application in a second, separate browser context, as a second
    ...                band member, and returns the id of its page.
    New Context    locale=${LOCALE}
    ${page}=    New Page    ${BASE_URL}/
    RETURN    ${page}[page_id]
