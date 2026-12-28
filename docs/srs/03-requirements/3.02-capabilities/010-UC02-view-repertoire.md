# 3.2.1 UC02 — View repertoire

| Field | Value |
|---|---|
| ID | UC02 |
| Name | View repertoire |
| Status | Active |
| Goal | The band member sees which songs have been added to the repertoire. |
| Primary actor | Band Member |
| Secondary actors | None |
| Trigger | The band member opens the application. |
| States/modes | all |
| Preconditions | None |
| Success postconditions | The band member sees all songs in the repertoire with their labels. No data is changed. |
| Failed postconditions | No data is changed. |

## Main success scenarios

### A – View songs

1. The band member opens the application.
2. The system shows the list of all songs in the repertoire, sorted by artist and title, with for each song its artist, title, length and labels.

## Alternative and error flows

### B – No songs added yet

1. The band member opens the application.
2. The system shows that no songs have been added yet; the use case ends.
