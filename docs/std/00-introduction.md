# Software Test Description — Music Band App

| Field | Value |
|---|---|
| Document | STD-MBA |
| Standard | J-STD-016-1995, Software Test Description |
| Status | Draft |
| Version | 0.3 |
| Date | 2026-12-30 |
| Based on | SRS-MBA version 0.4 |

## Table of contents

1. [Scope](01-scope.md)
2. [Referenced documents](02-referenced-documents.md)
3. [Test preparations](03-test-preparations.md)
4. Test descriptions
   - [4.1 Test analysis](04-test-descriptions/4.1-test-analysis/000-introduction.md)
     - [4.1.1 Functional suitability](04-test-descriptions/4.1-test-analysis/010-functional-suitability.md)
     - [4.1.2 Performance efficiency](04-test-descriptions/4.1-test-analysis/020-performance-efficiency.md)
     - [4.1.3 Compatibility](04-test-descriptions/4.1-test-analysis/030-compatibility.md)
     - [4.1.4 Interaction capability](04-test-descriptions/4.1-test-analysis/040-interaction-capability.md)
     - [4.1.5 Reliability](04-test-descriptions/4.1-test-analysis/050-reliability.md)
     - [4.1.6 Security](04-test-descriptions/4.1-test-analysis/060-security.md)
     - [4.1.7 Maintainability](04-test-descriptions/4.1-test-analysis/070-maintainability.md)
     - [4.1.8 Flexibility](04-test-descriptions/4.1-test-analysis/080-flexibility.md)
     - [4.1.9 Safety](04-test-descriptions/4.1-test-analysis/090-safety.md)
   - [4.2 Tests](04-test-descriptions/4.2-tests/000-introduction.md)
     - [4.2.1 STD.T01 View repertoire](04-test-descriptions/4.2-tests/010-T01-view-repertoire.md)
     - [4.2.2 STD.T02 Add song](04-test-descriptions/4.2-tests/020-T02-add-song.md)
     - [4.2.3 STD.T03 Song input validation](04-test-descriptions/4.2-tests/030-T03-song-input-validation.md)
     - [4.2.4 STD.T04 Song uniqueness](04-test-descriptions/4.2-tests/040-T04-song-uniqueness.md)
     - [4.2.5 STD.T05 Edit song](04-test-descriptions/4.2-tests/050-T05-edit-song.md)
     - [4.2.6 STD.T06 Label life cycle](04-test-descriptions/4.2-tests/060-T06-label-life-cycle.md)
     - [4.2.7 STD.T07 Failure handling](04-test-descriptions/4.2-tests/070-T07-failure-handling.md)
     - [4.2.8 STD.T08 Devices, browsers and installation](04-test-descriptions/4.2-tests/080-T08-devices-browsers-installation.md)
     - [4.2.9 STD.T09 Inspection checklist](04-test-descriptions/4.2-tests/900-T09-inspection-checklist.md)
5. [Requirements traceability](05-requirements-traceability.md)
6. [Notes](06-notes.md)

## Change history

| Version | Date | Status | Summary |
|---|---|---|---|
| 0.3 | 2026-12-30 | Draft | Test cases made independent: data set per test case, DS-2 added; T02, T03, T04 (TC08 edits Treasure), T05 (TC03) and T06 expected results based on the starting data set; T06-TC12 split into reload (TC12) and restart (TC13) |
| 0.2 | 2026-12-29 | Draft | Based on SRS 0.4 (PR_001 now via Use Case Test); test preparations (data set based on the band's set list), tests T01–T09 and traceability added |
| 0.1 | 2026-12-29 | Draft | Test analysis |
