# ID conventions

## Tests and test cases

- Test: `STD.T<nn>` in text, `T<nn>` in file names; two digits, sequential from `01`.
  Next number = highest ever used + 1 (including deleted).
- Test case within a test: `STD.T<nn>-TC<nn>` (e.g. `STD.T02-TC03`).
- Test situations in the test analysis section: `TS<n>` local to the test (e.g. MC/DC rows).
- Test files: `4.2-tests/<sort>-T<nn>-<kebab-name>.md`, sort prefixes in steps of 10, ordered by
  first covered use case, then other functional tests, then non-functional tests, and the
  checklist test always last (`900-T<nn>-inspection-checklist.md`).
- Clause numbers 4.2.x follow sort order and are derived, not identities.

## Test analysis files

Fixed names and order, see `iso25010-mapping.md`. Clause numbers 4.1.1–4.1.9.

## Stability

| Status | Rule |
|---|---|
| Draft | Tests/test cases may be renumbered; record in change history. |
| Baselined | IDs frozen. Added → next free number. Changed → same ID + `*Changed (vX.Y): <reason>*`. Deleted → keep heading, strike through content, `*Deleted (vX.Y): <reason>*`; never reuse. |

Deleted SRS requirements: remove from the analysis table (Draft) or strike through the row
(Baselined).
