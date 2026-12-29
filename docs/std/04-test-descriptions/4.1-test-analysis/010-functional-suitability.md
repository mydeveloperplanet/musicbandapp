### 4.1.1 Functional suitability

| Req ID | Short description | TMap technique | Coverage type |
|---|---|---|---|
| SRS.UC02_001 | Song list shows artist, title, length and labels of every song | Use Case Test | Checklist |
| SRS.UC02_002 | Songs ordered by title, then artist, case-insensitive | Data Combination Test | Equivalence classes + boundary value analysis |
| SRS.UC02_003 | Labels of a song shown alphabetically | Data Combination Test | Equivalence classes |
| SRS.UC02_004 | Empty repertoire gives a "no songs yet" message | Use Case Test | Equivalence classes + boundary value analysis |
| SRS.UC01_001 | Add a song; artist, title and length are mandatory | Use Case Test; Syntactic Test | Checklist; Checklist + boundary value analysis |
| SRS.UC01_002 | Select zero, one or more existing labels for a new song | Use Case Test | Checklist |
| SRS.UC01_003 | Invalid input or a vanished label is reported, nothing stored | Syntactic Test | Right paths / fault paths |
| SRS.UC01_004 | New song with existing artist and title (ignoring case) is rejected | Semantic Test | Modified condition/decision coverage |
| SRS.UC01_005 | Cancelling an add stores nothing | Use Case Test | Checklist |
| SRS.UC01_006 | Successful add is confirmed and the song appears in the list | Use Case Test | Checklist |
| SRS.UC03_001 | Change artist, title and length of a song | Use Case Test | Checklist |
| SRS.UC03_002 | Add and remove labels of one song without affecting others | Data Cycle Test | CRUD |
| SRS.UC03_003 | Invalid change or vanished label is reported, song unchanged | Syntactic Test | Right paths / fault paths |
| SRS.UC03_004 | Edit producing the artist and title of another song is rejected | Semantic Test | Modified condition/decision coverage |
| SRS.UC03_005 | Cancelling an edit leaves the song unchanged | Use Case Test | Checklist |
| SRS.UC03_006 | Successful edit is confirmed and shown in the list | Use Case Test | Checklist |
| SRS.UC04_001 | Labels listed alphabetically | Use Case Test | Checklist |
| SRS.UC04_002 | Create a label | Data Cycle Test | CRUD |
| SRS.UC04_003 | Label names unique ignoring case, on create and rename | Semantic Test | Modified condition/decision coverage |
| SRS.UC04_004 | Renamed label shows up on all songs using it | Data Cycle Test | CRUD |
| SRS.UC04_005 | Unused label is deleted only after confirmation | Decision Table Test | Multiple condition coverage |
| SRS.UC04_006 | Deleting a label used by a song is refused | Decision Table Test | Multiple condition coverage |
| SRS.UC04_007 | Cancelling create, rename or delete leaves labels unchanged | Use Case Test | Checklist |
| SRS.ID_001 | Entered data survives a page reload and a system restart | Data Cycle Test | CRUD |

The uniqueness rules (UC01_004, UC03_004, UC04_003) use MC/DC on the conditions "same artist /
name ignoring case and surrounding spaces", "same title" and, for edits and renames, "is another
song / label"; editing a song or label without changing its own name must be accepted.
Deleting a label depends on two independent conditions (confirmed, in use) whose four
combinations all have distinct, specified outcomes, so multiple condition coverage is used.
Sort orders are tested with equivalence classes for case differences and equal titles with
different artists; accents and digits get no special treatment.
