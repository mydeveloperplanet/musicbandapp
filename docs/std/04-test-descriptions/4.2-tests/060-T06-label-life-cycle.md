### 4.2.6 STD.T06 - Label life cycle

#### Test analysis

<u>Requirements:</u> SRS.UC04_001, SRS.UC04_002, SRS.UC04_003, SRS.UC04_004, SRS.UC04_005, SRS.UC04_006, SRS.UC04_007, SRS.ID_001

<u>Test basis:</u> SRS 3.2.4 UC04 Manage labels, SRS 3.5

<u>Technique:</u> Data Cycle Test — <u>Coverage type:</u> CRUD; Semantic Test — <u>Coverage type:</u> Modified condition/decision coverage; Decision Table Test — <u>Coverage type:</u> Multiple condition coverage

The label is followed through its life cycle: created, read in the label list and on songs,
updated (renamed) and deleted; finally all data is read again after a reload and a restart
(SRS.ID_001), split into a reload case and a restart case so the reload case can be automated. The uniqueness rule is tested with MC/DC: N = name equal to that of a label after
trimming and ignoring case, O = that label is another label than the one being renamed (always 1
when creating); reject = N AND O. Deletion is tested with a decision table on confirmed × in use.

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | Labels listed alphabetically, case-insensitive | SRS.UC04_001 |
| TS2 | Create (C) and read (R) a new label | SRS.UC04_002 |
| TS3 | Create: N=1 (case difference), O=1 → reject | SRS.UC04_003 |
| TS4 | Create: N=1 (surrounding spaces), O=1 → reject | SRS.UC04_003 |
| TS5 | Create: N=0 → accept (covered by TS2) | SRS.UC04_003 |
| TS6 | Rename: N=1, O=1 → reject | SRS.UC04_003 |
| TS7 | Rename: N=1, O=0 (own name, other case) → accept | SRS.UC04_003, SRS.UC04_004 |
| TS8 | Rename: N=0, O=1 → accept; new name read on all songs (U, R) | SRS.UC04_004 |
| TS9 | Cancel create and cancel rename | SRS.UC04_007 |
| TS10 | Delete: not confirmed, not in use → unchanged | SRS.UC04_005, SRS.UC04_007 |
| TS11 | Delete: not confirmed, in use → unchanged | SRS.UC04_006, SRS.UC04_007 |
| TS12 | Delete: confirmed, in use → refused | SRS.UC04_006 |
| TS13 | Delete: confirmed, not in use → deleted (D) | SRS.UC04_005 |
| TS14 | All data still present after a page reload | SRS.ID_001 |
| TS15 | All data still present after a restart of the system | SRS.ID_001 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T06-TC01 | TS1 |
| STD.T06-TC02 | TS2, TS5 |
| STD.T06-TC03 | TS3 |
| STD.T06-TC04 | TS4 |
| STD.T06-TC05 | TS9 |
| STD.T06-TC06 | TS7 |
| STD.T06-TC07 | TS6 |
| STD.T06-TC08 | TS8 |
| STD.T06-TC09 | TS10, TS11 |
| STD.T06-TC10 | TS12 |
| STD.T06-TC11 | TS13 |
| STD.T06-TC12 | TS14 |
| STD.T06-TC13 | TS15 |

#### Prerequisites

System started. Every test case starts from DS-1 (3.3). Test cases are independent of each other.

#### Test cases

##### STD.T06-TC01 - List labels

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to manage labels. | Labels in this order: Disco, funk, Medley, Toegift. | SRS.UC04_001 |

##### STD.T06-TC02 - Create label

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Create label Nederlandstalig, save. | List: Disco, funk, Medley, Nederlandstalig, Toegift. | SRS.UC04_002, SRS.UC04_003 |
| 2 | Add De Dijk / Dansen op de vulkaan / 4:05 with label Nederlandstalig, save. | Nederlandstalig was offered; the song is listed with label Nederlandstalig. | SRS.UC04_002 |

##### STD.T06-TC03 - Create duplicate, case difference

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Create label FUNK, save. | System shows that the label already exists; list unchanged (4 labels). | SRS.UC04_003 |

##### STD.T06-TC04 - Create duplicate, surrounding spaces

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Create label `"  Disco "`, save. | System shows that the label already exists; list unchanged (4 labels). | SRS.UC04_003 |

##### STD.T06-TC05 - Cancel create and rename

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to create a label, enter Live, cancel. | List shown, unchanged; no Live. | SRS.UC04_007 |
| 2 | Choose to rename Medley, enter Medleys, cancel. | List shown; Medley still present, no Medleys. | SRS.UC04_007 |

##### STD.T06-TC06 - Rename to own name in other case

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Rename funk to Funk, save. | List: Disco, Funk, Medley, Toegift. | SRS.UC04_003, SRS.UC04_004 |
| 2 | Open the song list. | Uptown Funk shows Disco, Funk. | SRS.UC04_004 |

##### STD.T06-TC07 - Rename to name of another label

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Rename Toegift to `" FUNK"`, save. | System shows that the label already exists; Toegift and funk both unchanged. | SRS.UC04_003 |

##### STD.T06-TC08 - Rename applies to all songs

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Rename Toegift to Encore, save. | List: Disco, Encore, funk, Medley. | SRS.UC04_004 |
| 2 | Open the song list. | le freak: Encore. I Will Survive (The Hermes House Band): Disco, Encore. No song shows Toegift. | SRS.UC04_004 |

##### STD.T06-TC09 - Deletion not confirmed

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to delete Medley. | System asks for confirmation. | SRS.UC04_005 |
| 2 | Do not confirm. | List shown; Medley still present. | SRS.UC04_007 |
| 3 | Choose to delete Disco, do not confirm. | List shown; Disco still present; songs keep Disco. | SRS.UC04_007 |

##### STD.T06-TC10 - Delete label in use

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to delete Disco, confirm. | System shows that the label is in use; Disco still present. | SRS.UC04_006 |
| 2 | Open the song list. | Uptown Funk, I Will Survive (Gloria Gaynor) and I Will Survive (The Hermes House Band) still show Disco. | SRS.UC04_006 |

##### STD.T06-TC11 - Delete unused label

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to delete Medley, confirm. | List: Disco, funk, Toegift. | SRS.UC04_005 |
| 2 | Choose to add a song. | Medley is not offered. Cancel. | SRS.UC04_005 |

##### STD.T06-TC12 - Persistence after reload

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Create label Nederlandstalig, rename funk to Funk, delete Medley (confirm). | List: Disco, Funk, Nederlandstalig, Toegift. | – |
| 2 | Reload the browser page; open labels and song list. | Labels: Disco, Funk, Nederlandstalig, Toegift. Songs as in DS-1 with funk replaced by Funk. | SRS.ID_001 |

##### STD.T06-TC13 - Persistence after restart

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Create label Nederlandstalig, rename funk to Funk, delete Medley (confirm). | List: Disco, Funk, Nederlandstalig, Toegift. | – |
| 2 | Run `docker compose down` followed by `docker compose up -d` (volumes kept). | System is available again. | – |
| 3 | Open labels and song list. | Labels: Disco, Funk, Nederlandstalig, Toegift. Songs as in DS-1 with funk replaced by Funk. | SRS.ID_001 |

#### Evaluation criteria

The test passes when every step shows the expected result.
