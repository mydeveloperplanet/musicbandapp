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
| TS8 | 1 | 0 | 1 | Accept | Edit: same artist as other songs, own title differs from theirs | SRS.UC03_004 |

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

System started with DS-1 (3.3) without S5 (I Will Survive by The Hermes House Band); TC03 adds it. Test cases are executed in order.

#### Test cases

##### STD.T04-TC01 - Add duplicate, case difference

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add BRUNO MARS / uptown funk / 4:35, save. | System shows that the song already exists; nothing stored; still one Uptown Funk in the list. | SRS.UC01_004 |

##### STD.T04-TC02 - Add duplicate, surrounding spaces

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add `"  Bruno Mars "` / `"Treasure  "` / 2:58, save. | System shows that the song already exists; nothing stored; still one Treasure in the list. | SRS.UC01_004 |

##### STD.T04-TC03 - Add same title, other artist

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add The Hermes House Band / I Will Survive / 3:45, save. | Save confirmed; list shows I Will Survive (Gloria Gaynor) followed by I Will Survive (The Hermes House Band). | SRS.UC01_004 |

##### STD.T04-TC04 - Add same artist, other title

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add Bruno Mars / Locked out of Heaven / 3:53, save. | Save confirmed; Locked out of Heaven (Bruno Mars) is listed. | SRS.UC01_004 |

##### STD.T04-TC05 - Edit into duplicate of another song

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit I Will Survive (The Hermes House Band): artist `" gloria gaynor "`, title I Will Survive, save. | System shows that the song already exists; I Will Survive (The Hermes House Band, 3:45) is unchanged. | SRS.UC03_004 |

##### STD.T04-TC06 - Edit, same title as another song

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit I Will Survive (The Hermes House Band): keep artist and title, set length 3:50, save. | Save confirmed; I Will Survive (The Hermes House Band) shows 3:50. | SRS.UC03_004 |

##### STD.T04-TC07 - Edit own artist and title in other case

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit I Will Survive (Gloria Gaynor): title I WILL SURVIVE, save. | Save confirmed; the song shows title I WILL SURVIVE. | SRS.UC03_004 |

##### STD.T04-TC08 - Edit, artist of another song, other title

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Locked out of Heaven (Bruno Mars): keep artist Bruno Mars (also the artist of Treasure and Uptown Funk) and title, set length 3:55, save. | Save confirmed; Locked out of Heaven shows 3:55. | SRS.UC03_004 |

#### Evaluation criteria

The test passes when every step shows the expected result.
