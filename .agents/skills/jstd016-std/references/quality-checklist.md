# Quality checklist

## Phase 1 – Test analysis

- [ ] All nine ISO 25010:2023 characteristic files exist, in the fixed order.
- [ ] Every SRS requirement ID (clause 3) occurs in exactly one table; no IDs that do not exist in the SRS.
- [ ] Table columns are exactly: Req ID | Short description | TMap technique | Coverage type.
- [ ] No test method column, no test ID column.
- [ ] Every Inspection requirement has technique `Checklist`.
- [ ] Technique and coverage type are consistent with `tmap-techniques.md`.
- [ ] Error Guessing / Exploratory Testing is never the only technique for a requirement.
- [ ] Short descriptions are one line, English, not copied from the SRS.
- [ ] Clauses 3, 4.2 and 5 state they follow after review.
- [ ] The report asks the user to review the analysis; no tests were written.

## Phase 2 – Tests

- [ ] Every test starts with a "Test analysis" section (requirements, basis, technique, coverage, test situations, logical test cases).
- [ ] Requirements are combined according to `grouping-rules.md`; no unjustified single-requirement tests.
- [ ] Every requirement is covered by at least one test case; every test situation by at least one test case.
- [ ] Every test case names its starting data set and is independent of other test cases (no order dependency).
- [ ] Every expected result can be derived from the case's own data set and steps only.
- [ ] No test case mixes automatable steps with manual or infrastructure steps.
- [ ] Fault-path test cases contain one invalid situation each.
- [ ] Concrete test data and expected results in every step; Req ID per step where relevant.
- [ ] One checklist test, last, containing all Inspection requirements with tick boxes.
- [ ] Technique per test matches the analysis.
- [ ] Traceability tables A and B are complete and consistent.
- [ ] TOC and change history updated; all links resolve.
