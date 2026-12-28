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

A.6.b.1. The system finds that a song with the same artist and title, ignoring upper/lower case, already exists.

A.6.b.2. The system shows that the song already exists and stores nothing.

A.6.b.3. The band member changes the input and continues with A.3.

### D – Cancel

Also applies to A.4 and A.5.

A.3.1. The band member cancels instead of saving.

A.3.2. The system stores nothing and shows the song list; the use case ends.
