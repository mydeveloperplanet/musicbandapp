### 4.2.5 STD.T05 - Edit song

#### Test analysis

<u>Requirements:</u> SRS.UC03_001, SRS.UC03_002, SRS.UC03_005, SRS.UC03_006, SRS.PR_001

<u>Test basis:</u> SRS 3.2.3 UC03 Edit song (flows A and D), SRS 3.13

<u>Technique:</u> Use Case Test — <u>Coverage type:</u> Checklist; Data Cycle Test — <u>Coverage type:</u> CRUD

The right paths of UC03 are tested together. The labels of a song are treated as a data cycle:
after adding and removing labels on one song, the labels of the other songs sharing those labels
are read to verify they are unchanged. Simultaneous use by two band members (SRS.PR_001) is
tested here because editing different songs in parallel is its most likely situation.

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | Edit form shows current artist, title, length and labels | SRS.UC03_001 |
| TS2 | Artist, title and length changed | SRS.UC03_001 |
| TS3 | All existing labels offered | SRS.UC03_002 |
| TS4 | Label added and another removed in one save | SRS.UC03_002 |
| TS5 | All labels removed from a song | SRS.UC03_002 |
| TS6 | Other songs using the same labels keep their labels (Read after Update) | SRS.UC03_002 |
| TS7 | Save confirmed and changed song shown in the list | SRS.UC03_006 |
| TS8 | Cancel after changing details | SRS.UC03_005 |
| TS9 | Cancel after changing labels | SRS.UC03_005 |
| TS10 | Two sessions save changes to different songs at the same time; both are stored | SRS.PR_001 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T05-TC01 | TS1, TS2, TS7 |
| STD.T05-TC02 | TS3, TS4, TS6, TS7 |
| STD.T05-TC03 | TS5, TS6, TS7 |
| STD.T05-TC04 | TS8 |
| STD.T05-TC05 | TS9 |
| STD.T05-TC06 | TS10 |

#### Prerequisites

System started with DS-1 (3.3). Test cases are executed in order. TC06 needs two browsers (or
two devices), operated by two testers or by one tester alternating quickly.

#### Test cases

##### STD.T05-TC01 - Change song details

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to edit Africa (Toto). | Form shows Toto, Africa, 4:55, no labels. | SRS.UC03_001 |
| 2 | Change to TOTO / Africa (Live) / 5:10, save. | Save confirmed; list shows Africa (Live) (TOTO, 5:10). | SRS.UC03_001, SRS.UC03_006 |

##### STD.T05-TC02 - Add and remove a label

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Yesterday (The Beatles). | Form shows label Ballad selected; offered labels Ballad, Encore, rock, Unused. | SRS.UC03_001, SRS.UC03_002 |
| 2 | Deselect Ballad, select Encore, save. | Save confirmed; Yesterday (The Beatles) shows label Encore only. | SRS.UC03_002, SRS.UC03_006 |
| 3 | Check Bohemian Rhapsody and Yesterday (Ray Charles). | Bohemian Rhapsody: Ballad, rock. Yesterday (Ray Charles): Ballad, Encore. | SRS.UC03_002 |

##### STD.T05-TC03 - Remove all labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit dancing queen (abba), deselect Encore, save. | Save confirmed; dancing queen shows no labels. | SRS.UC03_002, SRS.UC03_006 |
| 2 | Check Yesterday (Ray Charles) and Yesterday (The Beatles). | Both still show label Encore. | SRS.UC03_002 |

##### STD.T05-TC04 - Cancel after changing details

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Bohemian Rhapsody, change length to 6:10 and title to Bo Rhap, cancel. | Song list shown; Bohemian Rhapsody (Queen, 5:55) unchanged. | SRS.UC03_005 |

##### STD.T05-TC05 - Cancel after changing labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Bohemian Rhapsody, deselect rock, select Unused, cancel. | Song list shown; Bohemian Rhapsody still shows Ballad, rock. | SRS.UC03_005 |
| 2 | Reload the page. | Bohemian Rhapsody still shows Ballad, rock. | SRS.UC03_005 |

##### STD.T05-TC06 - Two band members at the same time

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Session 1 (browser A) and session 2 (browser B) open the song list. | Both show the same songs. | SRS.PR_001 |
| 2 | Session 1 opens edit for Bohemian Rhapsody, session 2 opens edit for dancing queen. | Both forms are shown. | SRS.PR_001 |
| 3 | Session 1 sets length 6:00, session 2 sets title Dancing Queen; both save within a few seconds of each other. | Both saves are confirmed. | SRS.PR_001 |
| 4 | Both sessions reload the song list. | Both show Bohemian Rhapsody 6:00 and Dancing Queen (abba). | SRS.PR_001 |

#### Evaluation criteria

The test passes when every step shows the expected result.
