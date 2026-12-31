### 4.2.2 STD.T02 - Add song

#### Test analysis

<u>Requirements:</u> SRS.UC01_001, SRS.UC01_002, SRS.UC01_005, SRS.UC01_006, SRS.SP_001

<u>Test basis:</u> SRS 3.2.2 UC01 Add song (flows A and D), SRS 3.8

<u>Technique:</u> Use Case Test — <u>Coverage type:</u> Checklist

The right paths of UC01 are tested together: adding with zero, one and several labels, and
cancelling at each point where the flow allows it. All steps are executed without logging in,
which demonstrates SRS.SP_001. Validation and uniqueness are tested in STD.T03 and STD.T04.

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | Add a song without labels | SRS.UC01_001 |
| TS2 | Add a song with one label | SRS.UC01_002 |
| TS3 | Add a song with several labels | SRS.UC01_002 |
| TS4 | All existing labels are offered | SRS.UC01_002 |
| TS5 | Cancel after entering details (A.3) | SRS.UC01_005 |
| TS6 | Cancel after selecting labels (A.4) | SRS.UC01_005 |
| TS7 | Save is confirmed and the new song is in the list | SRS.UC01_006 |
| TS8 | No login is asked when opening and using the app | SRS.SP_001 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T02-TC01 | TS1, TS7, TS8 |
| STD.T02-TC02 | TS3, TS4, TS7 |
| STD.T02-TC03 | TS2, TS7 |
| STD.T02-TC04 | TS5 |
| STD.T02-TC05 | TS6 |

#### Prerequisites

System started. Every test case starts from DS-1 (3.3) in a browser without stored cookies or
sessions. Test cases are independent of each other.

#### Test cases

##### STD.T02-TC01 - Add song without labels, without login

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Open the Music Band App in a fresh private browser window. | Song list is shown directly; no login page or credential prompt. | SRS.SP_001 |
| 2 | Choose to add a song. | Form asks for artist, title, length and optionally labels. | SRS.UC01_001 |
| 3 | Enter Kool & the Gang / Fresh / 3:20, select no labels, save. | Save is confirmed; song list shows Fresh (Kool & the Gang, 3:20) without labels, first in the list, before I Will Survive (Gloria Gaynor). | SRS.UC01_001, SRS.UC01_006 |

##### STD.T02-TC02 - Add song with several labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to add a song. | Labels offered: Disco, funk, Medley, Toegift. | SRS.UC01_002 |
| 2 | Enter Sister Sledge / We Are Family / 3:37, select Disco and Toegift, save. | Save is confirmed; list shows We Are Family (Sister Sledge, 3:37) with labels Disco, Toegift. | SRS.UC01_002, SRS.UC01_006 |

##### STD.T02-TC03 - Add song with one label

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add Pharrell Williams / Daft Punk / Nile Rodgers / Get Lucky / 4:08 with label funk, save. | Save is confirmed; list shows Get Lucky (Pharrell Williams / Daft Punk / Nile Rodgers, 4:08) with label funk. | SRS.UC01_002, SRS.UC01_006 |

##### STD.T02-TC04 - Cancel after entering details

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to add a song, enter Irene Cara / Fame / 3:30. | Values are in the form. | – |
| 2 | Cancel. | Song list is shown; Fame is not in it; 5 songs in total. | SRS.UC01_005 |

##### STD.T02-TC05 - Cancel after selecting labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to add a song, enter Irene Cara / Fame / 3:30, select Toegift. | Values and label are in the form. | – |
| 2 | Cancel. | Song list is shown; Fame is not in it; 5 songs in total. | SRS.UC01_005 |
| 3 | Reload the page. | Still 5 songs; Fame is absent. | SRS.UC01_005 |

#### Evaluation criteria

The test passes when every step shows the expected result.
