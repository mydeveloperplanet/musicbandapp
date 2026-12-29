# 3.2.2 UC01 — Add song

| Field | Value |
|---|---|
| ID | UC01 |
| Name | Add song |
| Status | Active |
| Goal | The band member adds a song to the repertoire, so that it can later be chosen for set lists. |
| Primary actor | Band Member |
| Secondary actors | None |
| Trigger | The band member chooses to add a song from the song list. |
| States/modes | all |
| Preconditions | None |
| Success postconditions | The song, with its selected labels if any, is stored in the repertoire and shown in the song list. |
| Failed postconditions | No song is stored. |

## Main success scenarios

### A – Add song

1. The band member chooses to add a song.
2. The system asks for the artist, title and length of the song, and optionally its labels.
3. The band member enters the artist, title and length.
4. Optionally, the band member selects one or more existing labels.
5. The band member saves.
6. The system checks the input and verifies that the song is not yet in the repertoire.
7. The system stores the song with its selected labels, confirms the save and shows the song list including the new song.

## Alternative and error flows

### B – Invalid input

A.6.a.1. The system finds that the input is invalid, or that a selected label no longer exists.

A.6.a.2. The system shows what is invalid and stores nothing.

A.6.a.3. The band member corrects the input and continues with A.3.

### C – Duplicate song

A.6.b.1. The system finds that a song with the same artist and title, ignoring upper/lower case and surrounding spaces, already exists.

A.6.b.2. The system shows that the song already exists and stores nothing.

A.6.b.3. The band member changes the input and continues with A.3.

### D – Cancel

Also applies to A.4 and A.5.

A.3.1. The band member cancels instead of saving.

A.3.2. The system stores nothing and shows the song list; the use case ends.

## Requirements

#### SRS.UC01_001 - Add song

The system shall enable the band member to add a song to the repertoire with an artist, a title and a length, all three of which are mandatory.

<u>Rationale:</u> The repertoire is the basis for choosing songs for set lists.

<u>Test method:</u> Test

#### SRS.UC01_002 - Select labels for a new song

The system shall offer the existing labels and enable the band member to optionally select one or more of them for the song being added.

<u>Rationale:</u> Labels characterize songs; only existing labels are used so that each label has one spelling (labels are created in UC04).

<u>Test method:</u> Test

#### SRS.UC01_003 - Reject invalid song input

When the input is invalid or a selected label no longer exists, the system shall show what is invalid and store nothing.

<u>Rationale:</u> Only complete and valid songs may enter the repertoire.

<u>Test method:</u> Test

#### SRS.UC01_004 - Reject duplicate song

The system shall reject a song whose artist and title, ignoring upper/lower case and surrounding spaces, are equal to those of a song already in the repertoire, show that the song already exists and store nothing.

<u>Rationale:</u> A song must occur only once in the repertoire.

<u>Test method:</u> Test

#### SRS.UC01_005 - Cancel adding a song

When the band member cancels adding a song, the system shall store nothing and show the song list.

<u>Rationale:</u> The band member must be able to abandon input without side effects.

<u>Test method:</u> Test

#### SRS.UC01_006 - Confirm added song

After storing the song, the system shall confirm the save and show the song list including the new song.

<u>Rationale:</u> The band member must know that the song was added.

<u>Test method:</u> Test
