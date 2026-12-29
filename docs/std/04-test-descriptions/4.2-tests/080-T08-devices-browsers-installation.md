### 4.2.8 STD.T08 - Devices, browsers and installation

#### Test analysis

<u>Requirements:</u> SRS.EN_002, SRS.EN_001, SRS.QF_001

<u>Test basis:</u> SRS 3.9, SRS 3.11

<u>Technique:</u> Use Case Test — <u>Coverage type:</u> Checklist

The system is installed on a band-hosted server and then used from every device of the device
matrix; on each device a short run through all use cases checks that they can be used without
horizontal scrolling. The test is executed periodically, not for every release.

Device matrix:

| Device | Browser | Screen |
|---|---|---|
| D1 Desktop | Chrome (latest) | ≥ 1280 px wide |
| D2 Desktop | Firefox (latest) | ≥ 1280 px wide |
| D3 Phone | Safari on iPhone (latest iOS) | portrait |
| D4 Tablet | Chrome on Android tablet (latest) | portrait and landscape |

<u>Test situations:</u>

| TS | Situation | Req ID |
|---|---|---|
| TS1 | Installation and start on a band-hosted server | SRS.EN_002 |
| TS2 | Use from a desktop browser | SRS.EN_001 |
| TS3 | Use from a phone browser | SRS.EN_001 |
| TS4 | Use from a tablet browser | SRS.EN_001 |
| TS5 | No horizontal scrolling on any screen size | SRS.QF_001 |

<u>Logical test cases:</u>

| Test case | Covers |
|---|---|
| STD.T08-TC01 | TS1 |
| STD.T08-TC02 | TS2, TS3, TS4, TS5 (once per device D1–D4) |

#### Prerequisites

Server and devices as in 3.1. Release of the version under test (Docker Compose file and
images) available on the server.

#### Test cases

##### STD.T08-TC01 - Install on a band-hosted server

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | On the server, run `docker compose up -d` with the release's Docker Compose file. | All services report running (`docker compose ps`). | SRS.EN_002 |
| 2 | From another computer, open `http://<server>:<port>/`. | The app opens with an empty repertoire. | SRS.EN_002 |
| 3 | Load DS-1 (3.3). | DS-1 is shown. | SRS.EN_002 |

##### STD.T08-TC02 - Use on device D1–D4

Execute once per device of the matrix and record the result per device.

| Step | Action | Expected result | Req ID |
|---|---|---|---|
| 1 | Open the app on the device. | Song list of DS-1 shown, fits the screen width. | SRS.EN_001, SRS.QF_001 |
| 2 | Add song `<device>` / Test Song / 3:00 with label Ballad. | Song stored and shown; form fits the screen width. | SRS.EN_001, SRS.QF_001 |
| 3 | Edit that song: length 3:10, remove Ballad. | Change stored and shown; form fits the screen width. | SRS.EN_001, SRS.QF_001 |
| 4 | Manage labels: create `<device>-label`, rename it to `<device>-tag`, delete it with confirmation. | Each action succeeds; dialogs and list fit the screen width. | SRS.EN_001, SRS.QF_001 |
| 5 | On D4 only: rotate to landscape and repeat step 1. | Layout adapts; no horizontal scrolling. | SRS.QF_001 |

| Device | Pass | Fail | Remarks |
|---|---|---|---|
| D1 | ☐ | ☐ | |
| D2 | ☐ | ☐ | |
| D3 | ☐ | ☐ | |
| D4 | ☐ | ☐ | |

#### Evaluation criteria

The test passes when TC01 shows the expected results and TC02 passes on all four devices;
"fits the screen width" means no horizontal scrolling is needed to reach any control or data.
