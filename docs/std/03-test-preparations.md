# 3 Test preparations

## 3.1 Hardware preparation

| Item | Used by | Description |
|---|---|---|
| Test workstation | All tests | Computer with Docker and Docker Compose. |
| Server | STD.T08 | Server hosted by the band (or a comparable machine) with Docker and Docker Compose, reachable over the network. |
| Devices | STD.T08 | Desktop computer, iPhone (Safari) and Android tablet (Chrome), connected to the same network as the server. |

## 3.2 Software preparation

The tests are automated. They run against the version under test in a local Docker Compose stack;
before each test the database is reset and the data set of the test (3.3) is loaded. The backend
and database services are referred to as `<backend>` and `<database>`.

Placeholders for validation values are taken from the OpenAPI specification (`api/openapi.yaml`)
of the version under test:

| Placeholder | Meaning |
|---|---|
| `<MAX_ARTIST>` | Maximum number of characters of an artist |
| `<MAX_TITLE>` | Maximum number of characters of a title |
| `<MAX_LABEL>` | Maximum number of characters of a label name |
| `<MIN_LENGTH>` | Shortest allowed song length |
| `<MAX_LENGTH>` | Longest allowed song length |
| `<BELOW_MIN_LENGTH>` | Length directly below `<MIN_LENGTH>` |
| `<ABOVE_MAX_LENGTH>` | Length directly above `<MAX_LENGTH>` |
| `<BAD_LENGTH_FORMAT>` | A length in a format the specification does not allow (e.g. `abc`) |

Notation `"A"×n` means a text of n characters `A`. Lengths are written as `m:ss`.

## 3.3 Other pre-test preparations

### DS-0 Empty repertoire

No songs and no labels.

### DS-1 Standard repertoire

Labels:

| Label | Used by |
|---|---|
| Disco | S2, S4, S5 |
| funk | S2 |
| Medley | – |
| Toegift | S3, S5 |

Songs:

| Song | Artist | Title | Length | Labels |
|---|---|---|---|---|
| S1 | Bruno Mars | Treasure | 2:58 | – |
| S2 | Bruno Mars | Uptown Funk | 4:30 | funk, Disco |
| S3 | Chic | le freak | 3:30 | Toegift |
| S4 | Gloria Gaynor | I Will Survive | 3:15 | Disco |
| S5 | The Hermes House Band | I Will Survive | 3:45 | Toegift, Disco |

DS-1 contains lower- and upper-case titles and labels, two songs with the same title, two songs by
the same artist, a song without labels, a song with several labels, labels used by one or more songs and an unused label.
Songs are taken from the band's set list; lengths are example values. Expected song list order:
S4, S5, S3, S1, S2.

### DS-2 Repertoire without duplicate title

DS-1 without S5 (I Will Survive by The Hermes House Band). All labels of DS-1 remain, so Toegift
is used by S3 only. Expected song list order: S4, S3, S1, S2.

Every test case starts from exactly one data set; test cases do not depend on each other.
