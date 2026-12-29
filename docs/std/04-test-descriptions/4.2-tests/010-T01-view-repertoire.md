### 4.2.1 STD.T01 - View repertoire

#### Test analysis

<u>Requirements:</u> SRS.UC02_001, SRS.UC02_002, SRS.UC02_003, SRS.UC02_004, SRS.EI_001

<u>Test basis:</u> SRS 3.2.1 UC02 View repertoire, SRS 3.3.2

<u>Technique:</u> Use Case Test — <u>Coverage type:</u> Checklist; Data Combination Test — <u>Coverage type:</u> Equivalence classes + boundary value analysis

All UC02 requirements concern the same screen and only read data, so they are tested together;
the web GUI (SRS.EI_001) is the interface used. The number of songs is tested at the boundary
0/1; the sort order with equivalence classes for case differences and equal titles.

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | 0 songs: "no songs added yet" message | SRS.UC02_004 |
| TS2 | 1 song: list shown, no message | SRS.UC02_004, SRS.UC02_001 |
| TS3 | Artist, title, length and labels shown for every song | SRS.UC02_001 |
| TS4 | Titles differing in case are sorted case-insensitively | SRS.UC02_002 |
| TS5 | Equal titles are sorted by artist | SRS.UC02_002 |
| TS6 | Several labels of a song shown alphabetically, case-insensitive | SRS.UC02_003 |
| TS7 | Song without labels shown without labels | SRS.UC02_001, SRS.UC02_003 |
| TS8 | Functions reached through the GUI in a web browser | SRS.EI_001 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T01-TC01 | TS1, TS8 |
| STD.T01-TC02 | TS2 |
| STD.T01-TC03 | TS3, TS4, TS5, TS6, TS7 |

#### Prerequisites

System started (3.2). TC01 and TC02 start from DS-0, TC03 from DS-1.

#### Test cases

##### STD.T01-TC01 - Empty repertoire

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Open the Music Band App in a desktop browser. | The app's GUI is shown in the browser. | SRS.EI_001 |
| 2 | Look at the song list. | A message states that no songs have been added yet; no song rows are shown. | SRS.UC02_004 |

##### STD.T01-TC02 - One song

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add song Bruno Mars / Treasure / 2:58 without labels. | Song is stored. | – |
| 2 | Open the song list. | One row: Bruno Mars, Treasure, 2:58, no labels. The "no songs" message is not shown. | SRS.UC02_001, SRS.UC02_004 |

##### STD.T01-TC03 - Standard repertoire

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Open the song list. | Five songs, in this order: I Will Survive (Gloria Gaynor), I Will Survive (The Hermes House Band), le freak (Chic), Treasure (Bruno Mars), Uptown Funk (Bruno Mars). | SRS.UC02_002 |
| 2 | Check every row. | Each row shows artist, title and length as in DS-1. | SRS.UC02_001 |
| 3 | Check the labels of Uptown Funk and of I Will Survive (The Hermes House Band). | Uptown Funk: Disco, funk. I Will Survive (The Hermes House Band): Disco, Toegift. | SRS.UC02_003 |
| 4 | Check the labels of Treasure. | No labels are shown. | SRS.UC02_001 |

#### Evaluation criteria

The test passes when every step shows the expected result.
