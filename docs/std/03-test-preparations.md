# 3 Test preparations

## 3.1 Hardware preparation

| Item | Used by | Description |
|---|---|---|
| Test workstation | All tests | Computer with Docker and Docker Compose, a desktop browser and a REST client (e.g. curl). |
| Server | STD.T08 | Server hosted by the band (or a comparable machine) with Docker and Docker Compose, reachable over the network. |
| Devices | STD.T08 | Desktop computer, iPhone (Safari) and Android tablet (Chrome), connected to the same network as the server. |

## 3.2 Software preparation

1. Check out the version under test and start the system with `docker compose up -d --build`.
2. Reset the database to empty before each test with `docker compose down -v` followed by
   `docker compose up -d`.
3. Load the data set required by the test (3.3), via the GUI or the REST API.
4. The service names of the backend and the database in the Docker Compose file are written as
   `<backend>` and `<database>` in the tests.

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

Notation `"A"×n` means a text of n characters `A`. Lengths in the tests are written as `m:ss`;
enter them in the format prescribed by the specification.

## 3.3 Other pre-test preparations

### DS-0 Empty repertoire

No songs and no labels.

### DS-1 Standard repertoire

Labels:

| Label | Used by |
|---|---|
| Ballad | S2, S4, S5 |
| Encore | S3, S5 |
| rock | S2 |
| Unused | – |

Songs:

| Song | Artist | Title | Length | Labels |
|---|---|---|---|---|
| S1 | Toto | Africa | 4:55 | – |
| S2 | Queen | Bohemian Rhapsody | 5:55 | rock, Ballad |
| S3 | abba | dancing queen | 3:51 | Encore |
| S4 | The Beatles | Yesterday | 2:05 | Ballad |
| S5 | Ray Charles | Yesterday | 2:47 | Encore, Ballad |

DS-1 contains lower- and upper-case titles, artists and labels, two songs with the same title, a
song without labels, a song with several labels, labels used by one or more songs and an unused
label. Expected song list order: S1, S2, S3, S5, S4.
