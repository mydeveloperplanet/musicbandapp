# 3.2.1 UC02 — View repertoire

| Field | Value |
|---|---|
| ID | UC02 |
| Name | View repertoire |
| Status | Active |
| Goal | The band member sees which songs have been added to the repertoire. |
| Primary actor | Band Member |
| Secondary actors | None |
| Trigger | The band member opens the Music Band App. |
| States/modes | all |
| Preconditions | None |
| Success postconditions | The band member sees all songs in the repertoire with their labels. No data is changed. |
| Failed postconditions | No data is changed. |

## Main success scenarios

### A – View songs

1. The band member opens the Music Band App.
2. The system shows the list of all songs in the repertoire, sorted by title and artist, with for each song its artist, title, length and labels.

## Alternative and error flows

### B – No songs added yet

1. The band member opens the Music Band App.
2. The system shows that no songs have been added yet; the use case ends.

## Requirements

#### SRS.UC02_001 - Show repertoire

The system shall show all songs in the repertoire, with for each song its artist, title, length and labels.

<u>Rationale:</u> Band members need an overview of the songs they can choose from when creating set lists.

<u>Test method:</u> Test

#### SRS.UC02_002 - Song sort order

The system shall show the songs sorted by title and then by artist, ignoring upper/lower case.

<u>Rationale:</u> A predictable order makes it easy to find a song in the repertoire.

<u>Test method:</u> Test

#### SRS.UC02_003 - Label sort order per song

The system shall show the labels of each song in alphabetical order.

<u>Rationale:</u> A consistent order makes the labels of different songs easy to compare.

<u>Test method:</u> Test

#### SRS.UC02_004 - Empty repertoire

When the repertoire contains no songs, the system shall show that no songs have been added yet.

<u>Rationale:</u> An empty list without explanation could be mistaken for a failure.

<u>Test method:</u> Test
