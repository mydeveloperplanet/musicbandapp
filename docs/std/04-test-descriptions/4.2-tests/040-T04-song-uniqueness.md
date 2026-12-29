### 4.2.4 STD.T04 - Song uniqueness

#### Test analysis

<u>Requirements:</u> SRS.UC01_004, SRS.UC03_004

<u>Test basis:</u> SRS 3.2.2 UC01 flow C, SRS 3.2.3 UC03 flow C

<u>Technique:</u> Semantic Test — <u>Coverage type:</u> Modified condition/decision coverage

Add and edit share the uniqueness rule. Conditions, compared after trimming surrounding spaces
and ignoring case: A = artist equal to that of an existing song, B = title equal to that of the
same song, C = that song is another song than the one being edited (always 1 when adding).
Decision: reject = A AND B AND C. MC/DC gives three situations for adding and four for editing.
Case difference and surrounding spaces are both used as values making A or B true.

<u>Test situations:</u>

| TS | A | B | C | Result | Values | Req ID |
|---|---|---|---|---|---|---|
| TS1 | 1 | 1 | 1 | Reject | Add: case difference | SRS.UC01_004 |
| TS2 | 1 | 1 | 1 | Reject | Add: surrounding spaces | SRS.UC01_004 |
| TS3 | 0 | 1 | 1 | Accept | Add: same title, other artist | SRS.UC01_004 |
| TS4 | 1 | 0 | 1 | Accept | Add: same artist, other title | SRS.UC01_004 |
| TS5 | 1 | 1 | 1 | Reject | Edit: becomes equal to another song (case and spaces) | SRS.UC03_004 |
| TS6 | 0 | 1 | 1 | Accept | Edit: same title as another song, other artist | SRS.UC03_004 |
| TS7 | 1 | 1 | 0 | Accept | Edit: song keeps its own artist and title (case change) | SRS.UC03_004 |
| TS8 | 1 | 0 | 1 | Accept | Edit: artist of another song, other title | SRS.UC03_004 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T04-TC01 | TS1 |
| STD.T04-TC02 | TS2 |
| STD.T04-TC03 | TS3 |
| STD.T04-TC04 | TS4 |
| STD.T04-TC05 | TS5 |
| STD.T04-TC06 | TS6 |
| STD.T04-TC07 | TS7 |
| STD.T04-TC08 | TS8 |

#### Prerequisites

System started with DS-1 (3.3). Test cases are executed in order.

#### Test cases

##### STD.T04-TC01 - Add duplicate, case difference

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add QUEEN / bohemian rhapsody / 6:00, save. | System shows that the song already exists; nothing stored; still one Bohemian Rhapsody in the list. | SRS.UC01_004 |

##### STD.T04-TC02 - Add duplicate, surrounding spaces

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add `"  Toto "` / `"Africa  "` / 4:55, save. | System shows that the song already exists; nothing stored; still one Africa in the list. | SRS.UC01_004 |

##### STD.T04-TC03 - Add same title, other artist

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add Weezer / Africa / 4:12, save. | Save confirmed; list shows Africa (Toto) followed by Africa (Weezer). | SRS.UC01_004 |

##### STD.T04-TC04 - Add same artist, other title

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add Queen / Radio Ga Ga / 5:48, save. | Save confirmed; Radio Ga Ga (Queen) is listed. | SRS.UC01_004 |

##### STD.T04-TC05 - Edit into duplicate of another song

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Yesterday (Ray Charles): artist `" the beatles "`, title Yesterday, save. | System shows that the song already exists; Yesterday (Ray Charles, 2:47) is unchanged. | SRS.UC03_004 |

##### STD.T04-TC06 - Edit, same title as another song

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Yesterday (Ray Charles): keep artist and title, set length 2:50, save. | Save confirmed; Yesterday (Ray Charles) shows 2:50. | SRS.UC03_004 |

##### STD.T04-TC07 - Edit own artist and title in other case

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Yesterday (The Beatles): title YESTERDAY, save. | Save confirmed; the song shows title YESTERDAY. | SRS.UC03_004 |

##### STD.T04-TC08 - Edit, artist of another song, other title

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Yesterday (Ray Charles): artist The Beatles, title Let It Be, save. | Save confirmed; Let It Be (The Beatles) is listed; Yesterday (Ray Charles) is gone. | SRS.UC03_004 |

#### Evaluation criteria

The test passes when every step shows the expected result.
