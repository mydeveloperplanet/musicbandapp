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
- Use case requirements are derived from the use case scenarios in the same file, only on explicit user request.
- A subclause without requirements states so explicitly.
- Deleted requirements (after baselining) are struck through and their IDs are never reused.

## Use cases (3.2.x)

- Use cases are written **without requirements**. Use case requirements (`SRS.UC<nn>_NNN`) are
  only derived from the scenarios when the user explicitly asks for them.
- The use case table (`Field | Value`) contains ID, name, status, goal, primary and secondary
  actors, trigger, states/modes, preconditions, success postconditions and failed
  postconditions. Goal, preconditions and postconditions are **rows in the table**, never
  separate headings.
- The software is always called **"the system"** in scenarios.
- Scenarios stay at a **high level of detail**: what the actor and the system do, not formats,
  field lists, limits, examples or message texts. Those details belong in the requirements.
- All scenarios are labelled with capital letters `A`, `B`, `C`, …: first the main success
  scenarios, then the alternative and error flows continue the sequence. Main scenario steps
  are numbered 1, 2, … and referenced as `<scenario>.<step>`, e.g. `A.3`.
- Alternative and error flows are in **one** section "Alternative and error flows", each with
  a heading `<letter> – <name>` (e.g. `B – Cancel`). Their steps are numbered after the step they
  branch from: `A.3.1`, `A.3.2`, …. If several flows branch from the same step, an extra
  lower-case letter is added per flow: `A.3.a.1`, `A.3.a.2` for the first, `A.3.b.1` for the
  second. No "Branches from:" line.
- Exception: when a flow branches from a very early step of a short main scenario (e.g. right
  after the first step), it is more readable to write the flow as a complete scenario that
  repeats the preceding main scenario step(s), numbered 1, 2, … like a main scenario
  (e.g. `B – No songs added yet`: 1. The band member opens the application. 2. The system …).
- A flow that applies to the same step of several scenarios is written once with
  "Also applies to B.3 and C.3."
- Error situations that are handled the same way (e.g. all validation errors and save failures
  of one step) are combined into **one** flow.
- There is no "Ends:" line. The last step of a flow states how it ends: "…; the use case ends.",
  "…; the use case fails." or "… and continues with A.4."
