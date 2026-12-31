### 4.2.3 STD.T03 - Song input validation

#### Test analysis

<u>Requirements:</u> SRS.UC01_001, SRS.UC01_003, SRS.UC03_003

<u>Test basis:</u> SRS 3.2.2 UC01 flow B, SRS 3.2.3 UC03 flow B; validation values from the OpenAPI specification (3.2)

<u>Technique:</u> Syntactic Test — <u>Coverage type:</u> Checklist + boundary value analysis; right paths / fault paths

Add and edit use the same input rules, so their field checks are combined. Every fault-path test
case contains exactly one invalid value; all other values are valid. Boundaries are tested with
the boundary value (valid) and the value just outside (invalid). A label that no longer exists is
produced by deleting it through the REST API while the form is open.

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | Artist, title and length at their maximum / minimum boundary: accepted | SRS.UC01_001 |
| TS2 | Artist empty | SRS.UC01_001, SRS.UC01_003 |
| TS3 | Artist only spaces (empty after trimming) | SRS.UC01_001, SRS.UC01_003 |
| TS4 | Artist `<MAX_ARTIST>` + 1 characters | SRS.UC01_003 |
| TS5 | Title empty | SRS.UC01_001, SRS.UC01_003 |
| TS6 | Title `<MAX_TITLE>` + 1 characters | SRS.UC01_003 |
| TS7 | Length empty | SRS.UC01_001, SRS.UC01_003 |
| TS8 | Length in a wrong format | SRS.UC01_003 |
| TS9 | Length directly below the minimum | SRS.UC01_003 |
| TS10 | Length directly above the maximum | SRS.UC01_003 |
| TS11 | Selected label deleted before saving a new song | SRS.UC01_003 |
| TS12 | Edit: artist cleared | SRS.UC03_003 |
| TS13 | Edit: length in a wrong format | SRS.UC03_003 |
| TS14 | Edit: selected label deleted before saving | SRS.UC03_003 |
| TS15 | Correcting the input after an error allows saving (flow B step 3) | SRS.UC01_003 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T03-TC01 | TS1 |
| STD.T03-TC02 | TS2, TS15 |
| STD.T03-TC03 | TS3 |
| STD.T03-TC04 | TS4 |
| STD.T03-TC05 | TS5 |
| STD.T03-TC06 | TS6 |
| STD.T03-TC07 | TS7 |
| STD.T03-TC08 | TS8 |
| STD.T03-TC09 | TS9 |
| STD.T03-TC10 | TS10 |
| STD.T03-TC11 | TS11 |
| STD.T03-TC12 | TS12 |
| STD.T03-TC13 | TS13 |
| STD.T03-TC14 | TS14 |

#### Prerequisites

System started. Every test case starts from DS-1 (3.3). Test cases are independent of each
other. Placeholder values looked up in the OpenAPI specification (3.2).

"Rejected" below means: the system shows which field is invalid, no song is stored or changed,
and after cancelling the song list still shows the songs of DS-1 unchanged (plus the song the
test case itself stored in an earlier step, if any).

#### Test cases

##### STD.T03-TC01 - Boundary values accepted

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist `"A"×<MAX_ARTIST>`, title `"T"×<MAX_TITLE>`, length `<MIN_LENGTH>`, save. | Save is confirmed; the song is listed with the full artist and title. | SRS.UC01_001 |
| 2 | Edit this song, set length to `<MAX_LENGTH>`, save. | Save is confirmed; the new length is shown. | SRS.UC01_001 |

##### STD.T03-TC02 - Artist empty, then corrected

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist empty, title Fame, length 3:30, save. | Rejected; artist is marked as mandatory. | SRS.UC01_001, SRS.UC01_003 |
| 2 | Enter artist Irene Cara, save. | Save is confirmed; Fame (Irene Cara) is listed. | SRS.UC01_003 |

##### STD.T03-TC03 - Artist only spaces

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist `"   "` (3 spaces), title Last Dance, length 3:20, save. | Rejected; artist is marked as mandatory. | SRS.UC01_001, SRS.UC01_003 |

##### STD.T03-TC04 - Artist too long

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist `"A"×(<MAX_ARTIST>+1)`, title Last Dance, length 3:20, save. | Rejected; artist is marked as too long. | SRS.UC01_003 |

##### STD.T03-TC05 - Title empty

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist Donna Summer, title empty, length 3:20, save. | Rejected; title is marked as mandatory. | SRS.UC01_001, SRS.UC01_003 |

##### STD.T03-TC06 - Title too long

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist Donna Summer, title `"T"×(<MAX_TITLE>+1)`, length 3:20, save. | Rejected; title is marked as too long. | SRS.UC01_003 |

##### STD.T03-TC07 - Length empty

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist Donna Summer, title Last Dance, length empty, save. | Rejected; length is marked as mandatory. | SRS.UC01_001, SRS.UC01_003 |

##### STD.T03-TC08 - Length wrong format

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist Donna Summer, title Last Dance, length `<BAD_LENGTH_FORMAT>`, save. | Rejected; length is marked as invalid. | SRS.UC01_003 |

##### STD.T03-TC09 - Length below minimum

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist Donna Summer, title Last Dance, length `<BELOW_MIN_LENGTH>`, save. | Rejected; length is marked as out of range. | SRS.UC01_003 |

##### STD.T03-TC10 - Length above maximum

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song with artist Donna Summer, title Last Dance, length `<ABOVE_MAX_LENGTH>`, save. | Rejected; length is marked as out of range. | SRS.UC01_003 |

##### STD.T03-TC11 - Label deleted while adding

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Add a song Donna Summer / Last Dance / 3:20 and select label Medley; do not save yet. | Label Medley is selected. | – |
| 2 | Delete label Medley through the REST API (label resource as defined in the OpenAPI specification). | API confirms the deletion. | – |
| 3 | Save the song. | Rejected; the system shows that the selected label no longer exists; Last Dance is not stored. | SRS.UC01_003 |

##### STD.T03-TC12 - Edit: artist cleared

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Treasure (Bruno Mars), clear the artist, save. | Rejected; artist is marked as mandatory; Treasure still shows Bruno Mars, 2:58. | SRS.UC03_003 |

##### STD.T03-TC13 - Edit: length wrong format

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Edit Treasure (Bruno Mars), set length to `<BAD_LENGTH_FORMAT>`, save. | Rejected; length is marked as invalid; Treasure still shows 2:58. | SRS.UC03_003 |

##### STD.T03-TC14 - Edit: label deleted while editing

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Create label Live via Manage labels. | Live is listed. | – |
| 2 | Edit Treasure (Bruno Mars), select label Live; do not save yet. | Live is selected. | – |
| 3 | Delete label Live through the REST API. | API confirms the deletion. | – |
| 4 | Save the song. | Rejected; the system shows that the label no longer exists; Treasure still has no labels. | SRS.UC03_003 |

#### Evaluation criteria

The test passes when every step shows the expected result and no rejected input has been stored.
