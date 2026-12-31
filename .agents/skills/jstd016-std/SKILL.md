---
name: jstd016-std
description: Creates or incrementally updates a Software Test Description (STD) conforming to J-STD-016-1995 (Annex H), split into one markdown file per clause under docs/std/. Works in two phases - first a TMap NEXT test analysis in clause 4 divided per ISO/IEC 25010:2023 quality characteristic (every SRS requirement with a short description, the chosen TMap test design technique and coverage type), and only after user review the tests themselves, combining requirements into common tests and collecting Inspection requirements in a separate checklist test. Use when the user asks to "write an STD", "create a software test description", "test analysis", "create test cases from the SRS", "update the STD", "TMap", or mentions J-STD-016 test documentation.
---

# J-STD-016 Software Test Description (TMap NEXT)

Produce and maintain an STD following J-STD-016-1995 (Software Test Description). Clause 4
(Test descriptions) starts with a **test analysis** according to TMap NEXT, divided per
ISO/IEC 25010:2023 quality characteristic, followed by the **tests**. Everything is written in
**English** (TMap NEXT is Dutch; use the English terms in `references/tmap-glossary.md`).

Supporting files (read them when indicated):

- `references/structure.md` – the STD outline as applied by this skill
- `references/tmap-techniques.md` – coverage types, TMap test design techniques, selection guide
- `references/iso25010-mapping.md` – the nine characteristics and how SRS requirements map to them
- `references/grouping-rules.md` – how to combine requirements into common tests
- `references/tmap-glossary.md` – Dutch → English TMap terms
- `references/id-conventions.md` – test IDs, file sort order, ID stability
- `references/quality-checklist.md` – self-check criteria per phase
- `templates/` – one template per output file

## Inputs

1. The SRS in `docs/srs/` (**required**, main input; if missing, stop and tell the user to create
   it first with the `jstd016-srs` skill). The test method per requirement comes from SRS clause 4
   (qualification provisions).
2. The SDD in `docs/sdd/` (optional, secondary): consult it only when the SRS is not sufficient to
   describe a test, e.g. interfaces (4.3) or flows (4.2) needed for actions and expected results.
   Never test the design itself.
3. Answers the user gives in the conversation.
4. Example domain data the user provides (e.g. a set list, product catalogue, customer list):
   the source for concrete test data. Before phase 2, ask the user for such example data when
   none is available. Take test data values from it and ask for missing facts (e.g. artists,
   authors) instead of inventing them; values that only need to be plausible (e.g. durations)
   may be chosen and are marked as example values in clause 3.
**Never read the source code.** Never invent behaviour: anything unclear, contradictory or
missing is asked in the conversation and left out of the STD until answered. Never add open
issues to the STD. Do not repeat SRS text verbatim: short descriptions summarise, tests refer to
SRS IDs.

## Two phases

The skill **always** works in two phases with a review stop in between.

### Phase 1 – Test analysis (clause 4.1)

Produce or update `04-test-descriptions/4.1-test-analysis/`:

- `000-introduction.md`: the TMap approach in a few sentences (test basis → coverage type → test
  design technique → test situations → logical test cases → physical test cases), the
  techniques used in this STD, and the note that requirements with test method Inspection are
  covered by the checklist test.
- One file per ISO/IEC 25010:2023 characteristic (fixed list and sort order in
  `references/iso25010-mapping.md`), each with one table:

  `| Req ID | Short description | TMap technique | Coverage type |`

  - **Every** SRS requirement (all clause 3 requirements, including use case requirements)
    appears in exactly one characteristic table. Allocate each requirement to the best-fitting
    characteristic; when the SRS does not state it, infer it and list inferred allocations in the
    report for review.
  - Short description: one line, own words, no copy of the SRS text.
  - TMap technique: chosen per `references/tmap-techniques.md`. Requirements whose SRS test method
    is **Inspection** get technique `Checklist` (coverage type `Checklist`). A requirement with
    Inspection **and** another method gets `Checklist` plus the technique for the other method
    (e.g. `Use Case Test; Checklist`).
  - Do **not** add a test method column or a test ID column.
  - A characteristic without requirements contains only: *No SRS requirements are allocated to
    this characteristic.*
- Below each table, at most a few sentences explaining non-obvious technique choices
  (e.g. why MC/DC instead of multiple condition coverage).

**Stop after phase 1.** Report to the user (allocations that were inferred, technique choices,
questions) and ask them to review the test analysis. Do not create tests in the same run, unless
the user explicitly said the analysis is already approved.

### Phase 2 – Tests (clause 4.2)

Only after the user approved the test analysis (or asks to create/update the tests while an
analysis exists):

1. Group requirements into tests following `references/grouping-rules.md`. **Never one test per
   requirement** by default: combine as much as makes sense (same use case/flow, same starting
   situation, same technique, time dependency). Present the proposed grouping (test ID, name,
   requirements) to the user and adjust if asked; then write the files.
2. One file per test in `04-test-descriptions/4.2-tests/` (`templates/4.2-test.md`):
   1. **Test analysis** – the TMap reasoning, briefly: requirements covered, test basis
      (SRS IDs/sections), technique and coverage type, the derived test situations (e.g. MC/DC
      table, equivalence classes with boundary values, path combinations, CRUD sequence) and how
      the logical test cases cover them.
   2. **Prerequisites / initial situation** – the data set (clause 3.3) and system state **per
      test case**. Every test case must be executable on its own: it starts from a named data set
      and never depends on the result or order of another test case. If a case needs data created
      by an earlier case, define a separate data set for that starting state, or let the case
      create the data in its own steps. Never write "test cases are executed in order".
   3. **Test cases** – physical test cases; each a step table
      `| Step | Action | Expected result | Req ID |`. Concrete test data values. Expected results
      follow only from the case's own starting data set and its own steps. Do not mix
      automatable steps (UI/API) with manual steps (infrastructure actions such as stopping or
      restarting services, physical devices, human judgement) in one test case; split them into
      separate cases so the automatable part can be automated.
   4. **Evaluation criteria** – pass/fail rule.
3. All Inspection requirements go into **one** separate checklist test
   (`templates/4.2-inspection-checklist.md`), always the last test. It has the short test
   analysis section and a table
   `| # | Req ID | Short description | What to inspect | Pass | Fail | Remarks |` with empty
   `☐` boxes to be ticked during execution.
4. Write clause 3 (test preparations) and clause 5 (traceability) based on the tests.

## Output layout (`docs/std/`)

See `references/structure.md`. Summary:

```
00-introduction.md
01-scope.md
02-referenced-documents.md
03-test-preparations.md
04-test-descriptions/
  4.1-test-analysis/000-introduction.md, 010-functional-suitability.md … 090-safety.md
  4.2-tests/000-introduction.md, <sort>-T<nn>-<kebab-name>.md, …, <last>-T<nn>-inspection-checklist.md
05-requirements-traceability.md
06-notes.md
```

In phase 1 only clauses 0, 1, 2, 4.1 and 6 are written; clauses 3, 4.2 and 5 contain the line
*To be completed after review of the test analysis.*

## Workflow

1. **Detect mode**: `docs/std/00-introduction.md` exists → update mode, else create mode.
   Determine the phase: no approved analysis → phase 1; user asks for tests and analysis exists →
   phase 2.
2. **Read** all `references/` files.
3. **Read** the whole SRS (version, all requirement IDs and titles, use cases, qualification
   matrix in clause 4). Read the SDD only where needed.
4. **Update mode:** read the existing STD; detect SRS changes since the SRS version recorded in
   `00-introduction.md` (new, changed, deleted requirements). Merge: new requirements are added to
   the analysis (phase 1) and, after review, to a fitting existing test or a new test; keep test
   IDs stable (`references/id-conventions.md`).
5. **Ask** about anything unclear before writing.
6. **Write/merge** with the templates.
7. **Update `00-introduction.md`**: version, SRS (and SDD) version based on, change history, TOC.
8. **Self-check** with `references/quality-checklist.md` for the phase.
9. **Report**: files changed, inferred allocations, technique choices worth reviewing, grouping
   (phase 2), SRS requirements not covered, open questions. In phase 1 end with an explicit request
   to review the test analysis.

## Status

New STD: `Draft`, version `0.1`. `Baselined` (`1.0`) only on explicit user request; then test IDs
are frozen.
