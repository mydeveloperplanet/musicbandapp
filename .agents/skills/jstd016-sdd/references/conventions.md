# Writing conventions (applied by the skill, never written into the SDD)

## General

- Lightweight: cover the main topics only. Prefer one sentence over a paragraph and one diagram
  over a table where possible. No elaborate design, no class-level detail.
- Use "will" for design statements (e.g. "SIC_002 will validate …"); "shall" is reserved for the SRS.
- Use the SRS terminology (actor names, use case names, IF-IDs, glossary terms) unchanged.
- State a fact once and reference it elsewhere (e.g. "see SDD.DD_003").
- **Do not repeat the SRS.** No functionality, business rules, validation rules, messages, sort
  orders or limits from the SRS; describe only how the design realises them and refer to the SRS
  ID. Bad: "Songs are sorted by artist, then title, ignoring case." Good: "Sorting is done by the
  backend when reading from the database (SRS.UC01_002)."
- No tables for identified items with descriptions (decisions, components, interfaces): always
  plain-text blocks. Tables are only used for document metadata, change history,
  glossary/acronyms, the main REST resources in 4.3 and the traceability matrix.
- **No implementation details**: no data representations/formats, field lists, status codes per
  endpoint, class/method/table/column names. Bad: "The length is stored as a whole number of
  seconds." These belong in the code, Liquibase scripts and OpenAPI specification.
- A clause without content states *"Not applicable."* or the reason; never leave a file empty
  or delete it.
- No open issues, TODOs or questions in the SDD. Unresolved points go to the user.
- Never derive or describe anything from the source code.

## Design decisions

- One decision per block, written as plain text (never a table), see `templates/decision-block.md`.
- The title names the decision, not the problem ("REST/JSON API between frontend and backend",
  not "Communication").
- The description says what is decided in the design (where/how) and, in one sentence if
  useful, why. Never restate the requirement it responds to. Alternatives and
  trade-offs belong in an ADR, not in the SDD.
- `Reference:` lists SRS requirement IDs (`SRS.XX_NNN`) and/or use cases (`UC01`); write
  exactly `System implementation` when no requirement covers it.
- `ADR:` only when an ADR exists for the decision.

## Software units

- Granularity: containers (deployable/runnable units: web frontend, backend application,
  database, external system). Add a component-level unit only when a sequence diagram needs it.
- Description: 1–3 sentences on its responsibility in the design. No technology or development
  type (technology is stated in the design decisions).
- `Reference:` lists the SRS requirements/use cases allocated to the unit, or
  `System implementation`.

## Sequence diagrams

- Participants: `actor` for SRS actors, `participant` for SIC units, `database` for a
  database unit, labelled with SIC ID and name on one line; the alias is `SIC<NNN>`
  (`participant "SIC_002 Backend application" as SIC002`; see `id-conventions.md`).
- Combine flows: one diagram covers several SRS flows using `alt`/`opt` (e.g. success, empty
  result and load failure). Split only when a diagram becomes hard to read; then group logically
  (e.g. success path + cancel in one, failure handling in another).
- Title `UC<nn> <Name> – <diagram name>`; the markdown file states the SRS flows covered.
- Messages at the level of user actions, HTTP requests (method + path pattern) and persistence
  operations ("store song"). No method names, no SQL, no field lists, no message texts.
- Show the response/return for each request and the error responses in error branches.
- No notes repeating the messages, no legend, no colours.

## Interfaces

- One block per interface (`templates/interface-block.md`) under its `4.3.x IF-<nn> — <name>`
  heading; the main REST resources (base paths, no methods) in a table (endpoint, purpose) with a reference to the OpenAPI
  specification for the detailed contract.
- Describe the design of the interface (type, protocol, resources/messages), not the functions
  behind it.

## Diagrams (general)

- PlantUML only; sources in `docs/sdd/diagrams/`, embedded as SVG with a link to the source.
- C4 diagrams use the stdlib include (`!include <C4/C4_Container>`); names (ID + name) only, no technology;
  `Rel` labels are only the IF-ID; never `SHOW_LEGEND()`.
