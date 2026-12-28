# 3.2.3 UC03 — Edit song

| Field | Value |
|---|---|
| ID | UC03 |
| Name | Edit song |
| Status | Active |
| Goal | The band member changes the details and labels of a song in the repertoire. |
| Primary actor | Band Member |
| Secondary actors | None |
| Trigger | The band member chooses to edit a song in the song list. |
| States/modes | all |
| Preconditions | The song exists in the repertoire. |
| Success postconditions | The changed song details and labels are stored and shown in the song list. Other songs keep their labels. |
| Failed postconditions | The song and its labels are unchanged. |

## Main success scenarios

### A – Edit song

1. The band member chooses to edit a song.
2. The system shows the artist, title, length and labels of the song.
3. Optionally, the band member changes the artist, title and/or length.
4. Optionally, the band member selects existing labels to add and/or deselects labels of the song.
5. The band member saves.
6. The system checks the input and verifies that no other song with the same artist and title exists.
7. The system stores the changes, confirms the save and shows the song list with the changed song.

A label that is deselected stays available for other songs, also when no song uses it any more.

## Alternative and error flows

### B – Invalid input

A.6.a.1. The system finds that the input is invalid, or that a selected label no longer exists.

A.6.a.2. The system shows what is invalid and stores nothing.

A.6.a.3. The band member corrects the input and continues with A.3.

### C – Duplicate song

A.6.b.1. The system finds that another song with the same artist and title, ignoring upper/lower case, already exists.

A.6.b.2. The system shows that the song already exists and stores nothing.

A.6.b.3. The band member changes the input and continues with A.3.

### D – Cancel

Also applies to A.4 and A.5.

A.3.1. The band member cancels instead of saving.

A.3.2. The system stores nothing and shows the song list; the use case ends.

## Requirements

#### SRS.UC03_001 - Edit song details

The system shall enable the band member to change the artist, title and length of a song in the repertoire.

<u>Rationale:</u> Mistakes in song details must be correctable.

<u>Test method:</u> Test

#### SRS.UC03_002 - Change labels of a song

The system shall offer the existing labels and enable the band member to add labels to and remove labels from a song, without changing the labels of other songs.

<u>Rationale:</u> The characterization of a song may change over time.

<u>Test method:</u> Test

#### SRS.UC03_003 - Removed label remains available

When a label is removed from a song, the system shall keep the label available for other songs, also when no song uses it any more.

<u>Rationale:</u> Labels are maintained independently of songs (UC04).

<u>Test method:</u> Test

#### SRS.UC03_004 - Reject invalid song changes

When the changed input is invalid or a selected label no longer exists, the system shall show what is invalid and leave the song and its labels unchanged.

<u>Rationale:</u> Only valid song data may be stored in the repertoire.

<u>Test method:</u> Test

#### SRS.UC03_005 - Reject duplicate song on edit

The system shall reject changes that give a song the same artist and title, ignoring upper/lower case, as another song in the repertoire, show that the song already exists and leave the song unchanged.

<u>Rationale:</u> A song must occur only once in the repertoire.

<u>Test method:</u> Test

#### SRS.UC03_006 - Cancel editing a song

When the band member cancels editing a song, the system shall leave the song and its labels unchanged and show the song list.

<u>Rationale:</u> The band member must be able to abandon changes without side effects.

<u>Test method:</u> Test

#### SRS.UC03_007 - Confirm changed song

After storing the changes, the system shall confirm the save and show the song list with the changed song.

<u>Rationale:</u> The band member must know that the changes were stored.

<u>Test method:</u> Test
