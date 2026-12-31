# 5 Requirements traceability

## A. SRS requirement → tests

| Req ID | Characteristic | Test(s) | Test cases |
|---|---|---|---|
| SRS.UC02_001 | Functional suitability | STD.T01 | STD.T01-TC02, STD.T01-TC03 |
| SRS.UC02_002 | Functional suitability | STD.T01 | STD.T01-TC03 |
| SRS.UC02_003 | Functional suitability | STD.T01 | STD.T01-TC03 |
| SRS.UC02_004 | Functional suitability | STD.T01 | STD.T01-TC01, STD.T01-TC02 |
| SRS.UC01_001 | Functional suitability | STD.T02, STD.T03 | STD.T02-TC01; STD.T03-TC01, TC02, TC03, TC05, TC07 |
| SRS.UC01_002 | Functional suitability | STD.T02 | STD.T02-TC02, STD.T02-TC03 |
| SRS.UC01_003 | Functional suitability | STD.T03 | STD.T03-TC02 – STD.T03-TC11 |
| SRS.UC01_004 | Functional suitability | STD.T04 | STD.T04-TC01 – STD.T04-TC04 |
| SRS.UC01_005 | Functional suitability | STD.T02 | STD.T02-TC04, STD.T02-TC05 |
| SRS.UC01_006 | Functional suitability | STD.T02 | STD.T02-TC01 – STD.T02-TC03 |
| SRS.UC03_001 | Functional suitability | STD.T05 | STD.T05-TC01, STD.T05-TC02 |
| SRS.UC03_002 | Functional suitability | STD.T05 | STD.T05-TC02, STD.T05-TC03 |
| SRS.UC03_003 | Functional suitability | STD.T03 | STD.T03-TC12 – STD.T03-TC14 |
| SRS.UC03_004 | Functional suitability | STD.T04 | STD.T04-TC05 – STD.T04-TC08 |
| SRS.UC03_005 | Functional suitability | STD.T05 | STD.T05-TC04, STD.T05-TC05 |
| SRS.UC03_006 | Functional suitability | STD.T05 | STD.T05-TC01 – STD.T05-TC03 |
| SRS.UC04_001 | Functional suitability | STD.T06 | STD.T06-TC01 |
| SRS.UC04_002 | Functional suitability | STD.T06 | STD.T06-TC02 |
| SRS.UC04_003 | Functional suitability | STD.T06 | STD.T06-TC02, TC03, TC04, TC06, TC07 |
| SRS.UC04_004 | Functional suitability | STD.T06 | STD.T06-TC06, STD.T06-TC08 |
| SRS.UC04_005 | Functional suitability | STD.T06 | STD.T06-TC09, STD.T06-TC11 |
| SRS.UC04_006 | Functional suitability | STD.T06 | STD.T06-TC10 |
| SRS.UC04_007 | Functional suitability | STD.T06 | STD.T06-TC05, STD.T06-TC09 |
| SRS.ID_001 | Functional suitability | STD.T06 | STD.T06-TC12, STD.T06-TC13 |
| SRS.PR_001 | Performance efficiency | STD.T05 | STD.T05-TC06 |
| SRS.EN_001 | Compatibility | STD.T08 | STD.T08-TC02 |
| SRS.EI_001 | Interaction capability | STD.T01 | STD.T01-TC01 |
| SRS.QF_001 | Interaction capability | STD.T08 | STD.T08-TC02 |
| SRS.OR_002 | Reliability | STD.T07 | STD.T07-TC01 – STD.T07-TC04 |
| SRS.SP_001 | Security | STD.T02 | STD.T02-TC01 |
| SRS.DC_001 | Maintainability | STD.T09 | item 1 |
| SRS.DC_002 | Maintainability | STD.T09 | item 2 |
| SRS.DC_003 | Maintainability | STD.T09 | item 3 |
| SRS.DC_004 | Maintainability | STD.T09 | item 4 |
| SRS.DC_005 | Maintainability | STD.T09 | item 5 |
| SRS.DC_006 | Maintainability | STD.T09 | item 6 |
| SRS.EN_002 | Flexibility | STD.T08 | STD.T08-TC01 |
| SRS.OR_001 | Flexibility | STD.T09 | item 7 |

## B. Test → SRS requirements

| Test | Requirements |
|---|---|
| STD.T01 | SRS.UC02_001, SRS.UC02_002, SRS.UC02_003, SRS.UC02_004, SRS.EI_001 |
| STD.T02 | SRS.UC01_001, SRS.UC01_002, SRS.UC01_005, SRS.UC01_006, SRS.SP_001 |
| STD.T03 | SRS.UC01_001, SRS.UC01_003, SRS.UC03_003 |
| STD.T04 | SRS.UC01_004, SRS.UC03_004 |
| STD.T05 | SRS.UC03_001, SRS.UC03_002, SRS.UC03_005, SRS.UC03_006, SRS.PR_001 |
| STD.T06 | SRS.UC04_001, SRS.UC04_002, SRS.UC04_003, SRS.UC04_004, SRS.UC04_005, SRS.UC04_006, SRS.UC04_007, SRS.ID_001 |
| STD.T07 | SRS.OR_002 |
| STD.T08 | SRS.EN_001, SRS.EN_002, SRS.QF_001 |
| STD.T09 | SRS.DC_001, SRS.DC_002, SRS.DC_003, SRS.DC_004, SRS.DC_005, SRS.DC_006, SRS.OR_001 |
