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
| Success postconditions | The song, with its labels if any, is stored in the repertoire and shown in the song list. |
| Failed postconditions | No song or label is stored. |

## Main success scenarios

### A – Add song

1. The band member chooses to add a song.
2. The system asks for the artist, title and length of the song.
3. The band member enters the artist, title and length and saves.
4. The system checks the input and verifies that the song is not yet in the repertoire.
5. The system stores the song, confirms the save and shows the song list including the new song.

### B – Add song with labels

1. The band member chooses to add a song.
2. The system asks for the artist, title and length of the song, and optionally its labels.
3. The band member enters the artist, title and length.
4. The band member adds one or more labels, each by picking an existing label suggested by the system or by typing a new one.
5. The band member saves.
6. The system checks the input, including the labels, and verifies that the song is not yet in the repertoire.
7. The system stores the song with its labels, creating labels that do not exist yet, confirms the save and shows the song list including the new song.

A label that differs only in upper/lower case from an existing label is the existing label. A label added more than once is stored once.

## Alternative and error flows

### C – Invalid input

Also applies to B.6.

A.4.a.1. The system finds that the input is invalid.

A.4.a.2. The system shows what is invalid and stores nothing.

A.4.a.3. The band member corrects the input and continues with A.3.

### D – Duplicate song

Also applies to B.6.

A.4.b.1. The system finds that a song with the same artist and title, ignoring upper/lower case, already exists.

A.4.b.2. The system shows that the song already exists and stores nothing.

A.4.b.3. The band member changes the input and continues with A.3.

### E – Cancel

Also applies to B.3–B.5.

A.3.1. The band member cancels instead of saving.

A.3.2. The system stores nothing and shows the song list; the use case ends.
