# Writing conventions

These conventions are used by the skill when writing the SRS. They are **not** part of the SRS
itself: never create a conventions file or a conventions section in `docs/srs/`.

## Requirements

- Every requirement has a project-unique ID `SRS.<PREFIX>_<NNN>` (see `id-conventions.md`).
- Requirements are stated with **shall**; statements with *should*/*may*/*will* are informative.
- Each requirement is written as a plain-text block (`templates/requirement-block.md`), **never
  as a table**:
  - **Heading** – `#### <ID> - <title>`: the ID and a short descriptive title
  - **Description** – paragraph directly below the heading: one testable "shall" statement
  - **Rationale** – a line `<u>Rationale:</u> <reason>`; one separate `<u>Rationale:</u>` line per reason
  - **Test method** – a line `<u>Test method:</u> <methods>`, one or more of Demonstration, Test,
    Analysis, Inspection, Special (in full words, see clause 4)
  - **Reference** – a line `<u>Reference:</u> <ID and section>` of the customer high-level requirements
    document (HLR) the requirement addresses. Present **only** if an HLR document exists;
    otherwise the line is omitted in every block.
  - The labels `Rationale:`, `Test method:` and `Reference:` are underlined with `<u>…</u>` (Markdown has no underline syntax).
  - Each element is a separate paragraph (blank line between them).
- Use case requirements are derived from the use case scenarios in the same file.
- A subclause without requirements states so explicitly.
- Deleted requirements (after baselining) are struck through and their IDs are never reused.

## Use cases (3.2.x)

- Each use case contains: ID, name, goal, primary and secondary actors, trigger, preconditions,
  one or more main success scenarios, one or more alternative scenarios, error and out-of-bounds
  handling, success postconditions and failed postconditions.
- Main success scenarios are named `S1`, `S2`, …; alternative scenarios `A1`, `A2`, …; error
  flows `E1`, `E2`, ….
- Steps are numbered per scenario starting at 1. A step is referenced as `<scenario>.<step>`,
  e.g. `S1.3`.
- Every alternative and error flow states:
  - **Branches from:** the scenario step where it starts (e.g. `S1 step 3`), or `any step`;
  - **Ends:** either `rejoins <scenario> at step <n>` or
    `use case fails (see Failed postconditions)`.
