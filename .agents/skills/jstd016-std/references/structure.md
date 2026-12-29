# STD structure (J-STD-016-1995, Software Test Description)

| File | Clause | Content | Phase |
|---|---|---|---|
| `00-introduction.md` | – | Identification table, status, version, based-on SRS/SDD versions, TOC, change history | 1, 2 |
| `01-scope.md` | 1 | 1.1 Identification, 1.2 System overview (2–4 own sentences: purpose of the system and the software; link to the SRS context diagram and the SRS; no history, organisations or sites), 1.3 Document overview (two-phase approach, TMap NEXT, ISO/IEC 25010:2023) | 1 |
| `02-referenced-documents.md` | 2 | SRS (version), SDD (version, if used), TMap NEXT, ISO/IEC 25010:2023, J-STD-016-1995 | 1 |
| `03-test-preparations.md` | 3 | 3.x per test group or for all tests: hardware preparation, software preparation (build, deployment, database state), other pre-test preparations (test data sets) | 2 |
| `04-test-descriptions/4.1-test-analysis/000-introduction.md` | 4.1 | TMap approach, techniques used, Inspection → checklist test | 1 |
| `04-test-descriptions/4.1-test-analysis/<sort>-<characteristic>.md` | 4.1.x | One table per ISO 25010 characteristic | 1 |
| `04-test-descriptions/4.2-tests/000-introduction.md` | 4.2 | Two or three sentences: one file per test, each starting with its test analysis; Inspection requirements in the last (checklist) test; traceability in clause 5. No overview table of the tests (the TOC in `00-introduction.md` and clause 5 already list them) | 2 |
| `04-test-descriptions/4.2-tests/<sort>-T<nn>-<name>.md` | 4.2.x | One test: test analysis, prerequisites, test cases, evaluation criteria | 2 |
| `04-test-descriptions/4.2-tests/<last>-T<nn>-inspection-checklist.md` | 4.2.x | Checklist test with all Inspection requirements | 2 |
| `05-requirements-traceability.md` | 5 | A: SRS requirement → test(s) and test cases; B: test → SRS requirements | 2 |
| `06-notes.md` | 6 | Glossary (TMap terms used), acronyms | 1 |

J-STD-016 test case items (H "4.x.y") are mapped onto the test template: requirements
addressed, prerequisite conditions, test inputs (actions/data), expected results, criteria for
evaluating results, test procedure (steps), assumptions and constraints (only if any).
