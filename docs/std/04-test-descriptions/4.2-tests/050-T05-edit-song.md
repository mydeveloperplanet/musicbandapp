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

System started. Every test case starts from DS-1 (3.3). Test cases are independent of each
other. TC06 needs two browsers (or
two devices), operated by two testers or by one tester alternating quickly.

#### Test cases

##### STD.T05-TC01 - Change song details

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to edit Treasure (Bruno Mars). | Form shows Bruno Mars, Treasure, 2:58, no labels. | SRS.UC03_001 |
| 2 | Change to BRUNO MARS / Treasure (Live) / 3:10, save. | Save confirmed; list shows Treasure (Live) (BRUNO MARS, 3:10). | SRS.UC03_001, SRS.UC03_006 |

##### STD.T05-TC02 - Add and remove a label

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit I Will Survive (Gloria Gaynor). | Form shows label Disco selected; offered labels Disco, funk, Medley, Toegift. | SRS.UC03_001, SRS.UC03_002 |
| 2 | Deselect Disco, select Toegift, save. | Save confirmed; I Will Survive (Gloria Gaynor) shows label Toegift only. | SRS.UC03_002, SRS.UC03_006 |
| 3 | Check Uptown Funk and I Will Survive (The Hermes House Band). | Uptown Funk: Disco, funk. I Will Survive (The Hermes House Band): Disco, Toegift. | SRS.UC03_002 |

##### STD.T05-TC03 - Remove all labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit le freak (Chic), deselect Toegift, save. | Save confirmed; le freak shows no labels. | SRS.UC03_002, SRS.UC03_006 |
| 2 | Check I Will Survive (The Hermes House Band). | It still shows labels Disco, Toegift. | SRS.UC03_002 |

##### STD.T05-TC04 - Cancel after changing details

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Uptown Funk, change length to 5:00 and title to Uptown, cancel. | Song list shown; Uptown Funk (Bruno Mars, 4:30) unchanged. | SRS.UC03_005 |

##### STD.T05-TC05 - Cancel after changing labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Uptown Funk, deselect funk, select Medley, cancel. | Song list shown; Uptown Funk still shows Disco, funk. | SRS.UC03_005 |
| 2 | Reload the page. | Uptown Funk still shows Disco, funk. | SRS.UC03_005 |

##### STD.T05-TC06 - Two band members at the same time

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Session 1 (browser A) and session 2 (browser B) open the song list. | Both show the same songs. | SRS.PR_001 |
| 2 | Session 1 opens edit for Uptown Funk, session 2 opens edit for le freak. | Both forms are shown. | SRS.PR_001 |
| 3 | Session 1 sets length 4:45, session 2 sets title Le Freak; both save within a few seconds of each other. | Both saves are confirmed. | SRS.PR_001 |
| 4 | Both sessions reload the song list. | Both show Uptown Funk 4:45 and Le Freak (Chic). | SRS.PR_001 |

#### Evaluation criteria

The test passes when every step shows the expected result.
