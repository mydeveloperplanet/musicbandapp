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

### D – Song no longer exists

A.6.c.1. The system finds that the song no longer exists.

A.6.c.2. The system shows that the song no longer exists, stores nothing and shows the song list; the use case fails.

### E – Cancel

Also applies to A.4 and A.5.

A.3.1. The band member cancels instead of saving.

A.3.2. The system stores nothing and shows the song list; the use case ends.
