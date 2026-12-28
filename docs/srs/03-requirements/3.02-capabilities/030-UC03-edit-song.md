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

### A – Edit song details

1. The band member chooses to edit a song.
2. The system shows the artist, title, length and labels of the song.
3. The band member changes the artist, title and/or length and saves.
4. The system checks the input and verifies that no other song with the same artist and title exists.
5. The system stores the changes, confirms the save and shows the song list with the changed song.

### B – Add label

1. The band member chooses to edit a song.
2. The system shows the artist, title, length and labels of the song.
3. The band member adds a label by picking an existing label suggested by the system or by typing a new one, and saves.
4. The system checks the labels.
5. The system stores the labels of the song, creating labels that do not exist yet, confirms the save and shows the song list with the changed song.

A label that differs only in upper/lower case from an existing label is the existing label. Adding a label the song already has changes nothing.

### C – Remove label

1. The band member chooses to edit a song.
2. The system shows the artist, title, length and labels of the song.
3. The band member removes one of the labels of the song and saves.
4. The system stores the labels of the song, confirms the save and shows the song list with the changed song.

A removed label stays available for other songs, also when no song uses it any more.

## Alternative and error flows

### D – Invalid input

Also applies to B.4.

A.4.a.1. The system finds that the input is invalid.

A.4.a.2. The system shows what is invalid and stores nothing.

A.4.a.3. The band member corrects the input and continues with A.3.

### E – Duplicate song

A.4.b.1. The system finds that another song with the same artist and title, ignoring upper/lower case, already exists.

A.4.b.2. The system shows that the song already exists and stores nothing.

A.4.b.3. The band member changes the input and continues with A.3.

### F – Song no longer exists

Also applies to B.4 and C.4.

A.4.c.1. The system finds that the song no longer exists.

A.4.c.2. The system shows that the song no longer exists, stores nothing and shows the song list; the use case fails.

### G – Cancel

Also applies to B.3 and C.3.

A.3.1. The band member cancels instead of saving.

A.3.2. The system stores nothing and shows the song list; the use case ends.
