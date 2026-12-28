# 4 Qualification provisions

## Test methods

| Test method | Description |
|---|---|
| Demonstration | Operation of the software item (or part) relying on observable functional operation, without instrumentation, special test equipment or subsequent analysis. |
| Test | Operation of the software item (or part) using instrumentation or special test equipment to collect data for later analysis. |
| Analysis | Processing of accumulated data obtained from other qualification methods (reduction, interpolation, extrapolation of test results). |
| Inspection | Visual examination of software item code, documentation, etc. |
| Special | Special tools, techniques, procedures, facilities or acceptance limits (described per requirement). |

## Requirement qualification matrix

| ID | Title | Clause | Demonstration | Test | Analysis | Inspection | Special | Remarks |
|---|---|---|---|---|---|---|---|---|
| SRS.UC02_001 | Show repertoire | 3.2.1 | | x | | | | |
| SRS.UC02_002 | Song sort order | 3.2.1 | | x | | | | |
| SRS.UC02_003 | Label sort order per song | 3.2.1 | | x | | | | |
| SRS.UC02_004 | Empty repertoire | 3.2.1 | | x | | | | |
| SRS.UC01_001 | Add song | 3.2.2 | | x | | | | |
| SRS.UC01_002 | Select labels for a new song | 3.2.2 | | x | | | | |
| SRS.UC01_003 | Reject invalid song input | 3.2.2 | | x | | | | |
| SRS.UC01_004 | Reject duplicate song | 3.2.2 | | x | | | | |
| SRS.UC01_005 | Cancel adding a song | 3.2.2 | | x | | | | |
| SRS.UC01_006 | Confirm added song | 3.2.2 | | x | | | | |
| SRS.UC03_001 | Edit song details | 3.2.3 | | x | | | | |
| SRS.UC03_002 | Change labels of a song | 3.2.3 | | x | | | | |
| SRS.UC03_003 | Removed label remains available | 3.2.3 | | x | | | | |
| SRS.UC03_004 | Reject invalid song changes | 3.2.3 | | x | | | | |
| SRS.UC03_005 | Reject duplicate song on edit | 3.2.3 | | x | | | | |
| SRS.UC03_006 | Cancel editing a song | 3.2.3 | | x | | | | |
| SRS.UC03_007 | Confirm changed song | 3.2.3 | | x | | | | |
| SRS.UC04_001 | List labels | 3.2.4 | | x | | | | |
| SRS.UC04_002 | Create label | 3.2.4 | | x | | | | |
| SRS.UC04_003 | Unique label names | 3.2.4 | | x | | | | |
| SRS.UC04_004 | Reject invalid label name | 3.2.4 | | x | | | | |
| SRS.UC04_005 | Rename label | 3.2.4 | | x | | | | |
| SRS.UC04_006 | Delete unused label | 3.2.4 | | x | | | | |
| SRS.UC04_007 | Refuse deleting a label in use | 3.2.4 | | x | | | | |
| SRS.UC04_008 | Cancel label changes | 3.2.4 | | x | | | | |
| SRS.EI_001 | Web-based user interface | 3.3.2 | x | | | | | |
| SRS.ID_001 | Persistent data | 3.5 | | x | | | | |
| SRS.SP_001 | No authentication | 3.8 | x | | | | | |
| SRS.EN_001 | Desktop, phone and tablet browsers | 3.9 | x | | | | | |
| SRS.EN_002 | Self-hosted | 3.9 | x | | | | | |
| SRS.QF_001 | Responsive layout | 3.11 | x | | | | | |
| SRS.DC_001 | Programming language Java | 3.12 | | | | x | | |
| SRS.DC_002 | Backend framework | 3.12 | | | | x | | |
| SRS.DC_003 | Frontend framework | 3.12 | | | | x | | |
| SRS.DC_004 | Database | 3.12 | | | | x | | |
| SRS.DC_005 | Database access | 3.12 | | | | x | | |
| SRS.DC_006 | Database migrations | 3.12 | | | | x | | |
| SRS.PR_001 | Simultaneous users | 3.13 | | x | | | | |
| SRS.OR_001 | One band per installation | 3.16 | | | | x | | |
| SRS.OR_002 | Failure handling | 3.16 | | x | | | | |
