### 4.2.7 STD.T07 - Failure handling

#### Test analysis

<u>Requirements:</u> SRS.OR_002

<u>Test basis:</u> SRS 3.16

<u>Technique:</u> Semantic Test — <u>Coverage type:</u> Right paths / fault paths

Failures are created by stopping one Docker Compose service. Two operations (load, store) × two
failing components (backend, database) give four fault paths, one failure per test case. After
each failure the service is restarted and the stored data is checked against DS-1.

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | Loading fails, backend unavailable | SRS.OR_002 |
| TS2 | Loading fails, database unavailable | SRS.OR_002 |
| TS3 | Storing fails, backend unavailable | SRS.OR_002 |
| TS4 | Storing fails, database unavailable | SRS.OR_002 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T07-TC01 | TS1 |
| STD.T07-TC02 | TS2 |
| STD.T07-TC03 | TS3 |
| STD.T07-TC04 | TS4 |

#### Prerequisites

System started with DS-1 (3.3). Service names `<backend>` and `<database>` as in the Docker
Compose file (3.2).

#### Test cases

##### STD.T07-TC01 - Load with backend unavailable

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Open the app; run `docker compose stop <backend>`. | – | – |
| 2 | Reload the song list. | The app informs the band member that the songs could not be loaded. | SRS.OR_002 |
| 3 | Run `docker compose start <backend>`; reload the song list. | Songs of DS-1 shown unchanged. | SRS.OR_002 |

##### STD.T07-TC02 - Load with database unavailable

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Run `docker compose stop <database>`. | – | – |
| 2 | Choose to manage labels. | The app informs the band member that the labels could not be loaded. | SRS.OR_002 |
| 3 | Run `docker compose start <database>`; open labels. | Labels of DS-1 shown unchanged. | SRS.OR_002 |

##### STD.T07-TC03 - Store with backend unavailable

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to add a song, enter Muse / Uprising / 5:04. | – | – |
| 2 | Run `docker compose stop <backend>`; save. | The app informs the band member that the song could not be stored. | SRS.OR_002 |
| 3 | Run `docker compose start <backend>`; open the song list. | Songs of DS-1 only; Uprising absent. | SRS.OR_002 |

##### STD.T07-TC04 - Store with database unavailable

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Choose to edit Bohemian Rhapsody, set length 6:30, deselect rock. | – | – |
| 2 | Run `docker compose stop <database>`; save. | The app informs the band member that the changes could not be stored. | SRS.OR_002 |
| 3 | Run `docker compose start <database>`; open the song list. | Bohemian Rhapsody unchanged: 5:55, Ballad, rock. | SRS.OR_002 |

#### Evaluation criteria

The test passes when every step shows the expected result.
