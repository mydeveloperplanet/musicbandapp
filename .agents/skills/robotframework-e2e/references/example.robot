*** Settings ***
Documentation     STD.T01 - Add a song
...
...               Verify that a user can add a song to the repertoire and that the system rejects
...               a song with invalid data.
...
...               Test design technique: Boundary value analysis.
...               Requirements: SRS-FR-001, SRS-FR-002.
Metadata          STD    STD.T01

Resource          ../resources/common.resource
Resource          ../resources/songs.resource

Suite Setup       Open Browser Session
Suite Teardown    Close Browser Session
Test Setup        Start Test With Data Set    DS-1    /songs
Test Teardown     End Test

Test Tags         STD.T01


*** Test Cases ***
STD.T01-TC01 Add a song with valid data
    [Tags]    STD.T01-TC01
    # 1. The user opens the form to add a song.
    Open Add Song Form
    # 2. The user enters a valid artist, title and length and saves.
    Fill Song Form    artist=Artist A    title=Title A    length=3:45
    Save Song Form
    # 3. The system shows the song in the repertoire, also after a reload.
    Song Should Be Listed    Artist A    Title A
    Reload
    Song Should Be Listed    Artist A    Title A

STD.T01-TC02 Title longer than the maximum is rejected
    [Tags]    STD.T01-TC02
    # 1. The user enters a title of <MAX_TITLE>+1 characters and saves.
    Open Add Song Form
    ${title}=    Evaluate    'A' * (${MAX_TITLE} + 1)
    Fill Song Form    artist=Artist A    title=${title}    length=3:45
    Save Song Form
    # 2. The system rejects the song and shows a validation message.
    Field Error Should Be    title    ${MSG_TITLE_TOO_LONG}

STD.T01-TC03 Add a song on a phone
    [Tags]    STD.T01-TC03
    Manual Test    Requires a physical phone on the same network as the server.
