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

## Level of detail of requirements

Requirements state **capabilities and guarantees**, not implementation details. The SRS must
not need an update when a small implementation detail changes.

- Write each requirement at the level of "what the actor can do" or "what the system
  guarantees": e.g. *"The system shall reject a song that is already in the repertoire."*
- **Leave out** (they belong in user story acceptance criteria or are left to implementation):
  exact message texts, field formats (e.g. `m:ss`), character limits and value ranges,
  trimming of spaces, sort details of secondary items, UI placement (e.g. "next to the field"),
  REST endpoints/HTTP status codes per use case, concurrency strategies, table/column details.
- Do **not** turn 3.5 Internal data into a field catalogue (lengths, ranges, uniqueness per
  column); keep it at the level of e.g. persistence.
- Use case requirements cover the use case's behaviour as a whole — the main capability,
  optional parts, rejection of invalid/duplicate input, cancel, and business rules such as
  "labels differing only in upper/lower case are the same label". The scenarios support and
  illustrate the requirements; requirements are not limited to what the scenarios leave out.
- Behaviour that applies to all use cases (e.g. "when loading or storing fails, the system
  informs the band member and leaves stored data unchanged") is stated **once** as a general
  requirement (e.g. 3.16 `SRS.OR_NNN`), not repeated per use case.
- A rule belongs to the use case where it happens (e.g. navigation to "Add song" belongs to
  UC Add song, or is already covered by its trigger), not to the use case it starts from.
- Do not add requirements for things that are obvious from the scenarios alone and carry no
  acceptance value.
- A subclause without requirements states so explicitly.
- Deleted requirements (after baselining) are struck through and their IDs are never reused.

## Use cases (3.2.x)

- Use cases are written **without requirements**. Use case requirements (`SRS.UC<nn>_NNN`) are
  only derived from the scenarios when the user explicitly asks for them.
- The use case table (`Field | Value`) contains ID, name, status, goal, primary and secondary
  actors, trigger, states/modes, preconditions, success postconditions and failed
  postconditions. Goal, preconditions and postconditions are **rows in the table**, never
  separate headings.
- The software is always called **"the system"** — in requirements ("The system shall …"),
  scenarios and all other SRS text; never "the software", "the application" or "the app".
  When an actor starts or opens it, the product name is used (e.g. "The band member opens the
  Music Band App."). Fixed J-STD-016 terms (clause titles such as "Software item …", test method
  definitions) are kept as in the standard.
- Scenarios stay at a **high level of detail**: what the actor and the system do, not formats,
  field lists, limits, examples or message texts. Those details are left out of the SRS
  (user story acceptance criteria or implementation).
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
  (e.g. `B – No songs added yet`: 1. The band member opens the Music Band App. 2. The system …).
- A flow that applies to the same step of several scenarios is written once with
  "Also applies to B.3 and C.3."
- Error situations that are handled the same way (e.g. all validation errors and save failures
  of one step) are combined into **one** flow.
- There is no "Ends:" line. The last step of a flow states how it ends: "…; the use case ends.",
  "…; the use case fails." or "… and continues with A.4."
