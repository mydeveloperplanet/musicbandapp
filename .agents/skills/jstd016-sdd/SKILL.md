---
name: jstd016-sdd
description: Creates or incrementally updates a lightweight Software Design Description (SDD) conforming to J-STD-016-1995 Annex G.2.4, split into one markdown file per clause and one file per use case for the concept of execution, under docs/sdd/. Derived from the SRS, user stories and ADRs; includes design decisions, a C4 container diagram, software units and PlantUML sequence diagrams per use case (main and error flows). Use when the user asks to "write an SDD", "create a software design description", "update the SDD", "document the architecture", "design decisions", "sequence diagrams for the use cases", or mentions J-STD-016 design documentation.
---

# J-STD-016 Software Design Description

Produce and maintain an SDD following J-STD-016-1995, Annex G.2.4. The SDD is a **lightweight,
high-level design**: it covers the main topics only (design decisions, an overview of the
containers/software units, the flows between them, and interfaces). It is not an elaborate
design. The SDD is written **incrementally**: each run either creates a new SDD or merges new
input into the existing one.

Supporting files (read them when indicated):

- `references/structure.md` – the G.2.4 outline as applied by this skill, and what each clause contains
- `references/conventions.md` – writing conventions for decisions, units, diagrams (used by the
  skill; **never** written into the SDD)
- `references/id-conventions.md` – DD/SIC/IF IDs, file sort order, ID stability
- `references/quality-checklist.md` – self-check criteria
- `templates/` – one template per output file, plus `decision-block.md`, `unit-block.md`,
  `interface-block.md`, `container-diagram.puml` and `sequence-diagram.puml`
- `../_shared/scripts/render-diagrams.sh` – shared by the J-STD-016 skills; renders all
  `.puml` files in a directory to SVG with the bundled `../_shared/scripts/plantuml.jar`
  (needs only Java, no internet)

## Inputs

1. The SRS in `docs/srs/` (**required**; if missing, stop and tell the user to create it first
   with the `jstd016-srs` skill)
2. User stories (`docs/stories/*.md`), especially their "Software design" sections
3. Architecture Decision Records (`docs/adr/NNNN-<title>.md`), if present
4. Answers the user gives in the conversation

**Never read or analyse the source code** (`backend/`, `frontend/`, …); the SDD is derived from
the documents above only. Never invent design: anything unclear, contradictory or missing is
asked as a question in the conversation (or listed in the final report) and left out of the SDD
until answered. **Never add open issues to the SDD.**

Out of scope:

- **Database design** (tables, columns, indexes, constraints, migrations). The schema is owned by
  the Liquibase scripts. The SDD only states, as a design decision, that the schema is managed by
  Liquibase, and treats the database as one container in the container diagram.
- Detailed design per class or Vue component (see "Detailed design").

User stories and conversation answers are working input only: never listed in
`02-referenced-documents.md`. The SRS (with its version) and every ADR used are listed there.

## Output layout (`docs/sdd/`)

```
00-introduction.md                    identification, status, version, change history, TOC
01-scope.md                           1.1 Identification, 1.2 System overview, 1.3 Document overview
02-referenced-documents.md            SRS (version), ADRs, external standards
03-design-decisions.md                3 software item-wide design decisions (SDD.DD_<NNN> blocks)
04-architectural-design/
  4.1-software-item-components.md     C4 container diagram + SIC_<NNN> blocks
  4.2-concept-of-execution/
    000-introduction.md               4.2 intro: runtime interaction, diagram conventions
    <sort>-UC<nn>-<kebab-name>/       4.2.x one folder per SRS use case
      010-<flow-name>.md              one diagram: the only file, holds 4.2.x (no 4.2.x.1)
      000-introduction.md             two or more diagrams: 4.2.x heading + link to the SRS use case
      <sort>-<flow-name>.md           two or more diagrams: 4.2.x.y one file per sequence diagram
  4.3-interface-design.md             4.3.1 identification, 4.3.x per interface (IF blocks, endpoint table)
05-detailed-design.md                 5 (default: no unit requires a detailed design)
06-requirements-traceability.md       SRS ↔ DD/SIC, both directions
07-notes.md                           glossary, acronyms
diagrams/
  container-diagram.puml / .svg
  sequence-UC<nn>-<flow-name>.puml / .svg   one per 4.2.x.y file, e.g. sequence-UC02-add-song.puml
```

The SDD contains **no conventions file or section**; `references/conventions.md` is applied by
the skill but never copied into the SDD.

## Do not repeat the SRS

The SRS specifies *what* the system does; the SDD describes only *how* the design realises it.
Never restate functionality, business rules, validation rules, messages, sort orders or limits
from the SRS. Mention SRS content only where it is needed to explain a design choice, and then
refer to the SRS ID instead of repeating the text. This applies to decisions, unit
descriptions, flow descriptions and interfaces.

## No implementation details

The SDD stays at architectural level. Leave to the implementation (code, Liquibase scripts,
OpenAPI specification): data representations and formats (e.g. how a value is stored or
converted), field lists, request/response bodies and status codes per endpoint, class, method,
table and column names, library configuration. A decision belongs in the SDD only when it shapes
the structure or interaction of the components.

## Design decisions (clause 3)

Each design decision is a plain-text block following `templates/decision-block.md` (same style
as the SRS requirement block, **never a table**):

- `####` heading `SDD.DD_<NNN> - <short title>`
- a description of the decision (what is decided in the design, where and how; one short
  paragraph; no restatement of SRS requirements)
- `<u>Reference:</u>` the SRS requirement IDs and/or use cases it responds to
  (e.g. `SRS.DC_001, SRS.UC01_002`), or exactly `System implementation` if no requirement covers it
- `<u>ADR:</u>` the ADR ID(s) — **only** if an ADR exists for the decision; otherwise omit the line

As required by G.2.4 clause 3, decisions responding to requirements designated critical (safety,
security or privacy) are placed in a separate subsection ("3.1 Safety, security and privacy
design decisions"); all others in "3.2 Other design decisions". Interface details (endpoints,
protocols, messages) are not design decisions: they belong in 4.3.

## Software item components (4.1)

- A **C4 container diagram** (`!include <C4/C4_Container>`, stdlib, no internet) based on
  `templates/container-diagram.puml`: the actors (same names as in the SRS context diagram), a
  `System_Boundary` named after the system, the containers and external systems; `Rel` labels
  are only the interface ID (`IF-<nn>`). Each container's name is its unit ID and name on one
  line (`Container(sic001, "SIC_001 Web frontend")`): no technology, no description, no legend.
- Every container (and, only when needed for clarity, a major component inside a container) is a
  **software unit** written as a plain-text block following `templates/unit-block.md`:
  `#### SIC_<NNN> - <name>`, a 1–3 sentence description of its responsibility in the design,
  and `<u>Reference:</u>` with the SRS requirement IDs and use cases allocated to it, or
  `System implementation`. No technology or development type lines: the technology is stated in
  the design decisions.
- Keep it short. Computer hardware resource utilization and program library are only stated if
  the SRS has requirements for them (3.10); otherwise one sentence states they are not specified.

## Concept of execution (4.2)

- `000-introduction.md`: a short description of the runtime interaction between the units and the
  diagram conventions (participants = actor + SIC units from 4.1). **No flow index.**
- Each active SRS use case is subclause 4.2.x in sort order, using the SRS sort prefix and name:
  every use case is a folder `<sort>-UC<nn>-<kebab-name>/`:
  - **one diagram** → the folder contains a single file `010-<flow-name>.md`
    (`templates/4.2-use-case.md`): 4.2.x heading, link to the SRS use case, the SRS flows covered,
    at most 2 sentences and the diagram. **No 4.2.x.1 subclause, no `000-introduction.md`.**
  - **two or more diagrams** → the folder contains `000-introduction.md`
    (4.2.x heading and link to the SRS use case) and one file per diagram `<sort>-<flow-name>.md`
    (subclause 4.2.x.y, `templates/4.2-flow.md`): heading, the SRS flows covered, at most 2
    sentences on design-relevant aspects, and the embedded diagram.
  - Restructure the folder content when the number of diagrams changes between one and more.
- **Combine flows** into one diagram where possible (main scenarios, cancel and error flows via
  `alt`/`opt`). Split into separate diagrams only when one diagram becomes hard to read, e.g.
  separate the success path from a group of failure handling. Typical: 1–3 diagrams per use case.
- Sequence diagrams follow `templates/sequence-diagram.puml`: participants are the actor and the
  SIC units, labelled with ID and name on one line (`participant "SIC_001 Web frontend" as SIC001`),
  never classes or methods; messages are high-level (e.g. `POST /api/songs` or "store song").
  No notes explaining the obvious, no legend.
- Every scenario and alternative/error flow in the SRS use case must be covered by at least one
  diagram.

## Interface design (4.3)

- Interfaces are written as plain-text blocks following `templates/interface-block.md`, never
  as a table.
- 4.3.1: a short paragraph listing the interfaces and referring to the container diagram in 4.1
  (no separate diagram unless it adds information).
- External interfaces **reuse the SRS IF-IDs** (`IF-01`, …). Internal interfaces between units
  continue the same sequence after the highest SRS IF-ID (see `references/id-conventions.md`).
- 4.3.x per interface: the subclause heading `4.3.x IF-<nn> — <name>` followed by the block:
  a short design description (type, protocol/communication method, data exchanged at the level of
  resources/messages), `<u>Interfacing entities:</u>` and `<u>Reference:</u>`. External entity
  characteristics are stated as assumptions or "When X does …, SIC_NNN will …".
- REST interfaces list only the **main resources** in a table (`Endpoint` | `Purpose`, e.g.
  `/api/songs` | "Songs and their labels"): base paths only, no HTTP methods, sub-resources or
  path parameters. State that the detailed contract
  (request/response bodies, status codes) is defined by the OpenAPI specification. No responses,
  fields or status codes in the SDD; no database tables.

## Detailed design (5)

By default `05-detailed-design.md` states: *"No software unit requires a detailed design; the
architectural design in clause 4 is sufficient."* Add a 5.x subclause (`5.x SIC_<NNN> — <name>`)
**only** when the user asks for it or a unit clearly needs it (e.g. a non-trivial algorithm or
state machine) — ask the user first.

## ADRs

- If `docs/adr/` exists, read every ADR. Every **accepted** ADR must be reflected in at least one
  DD (with the `<u>ADR:</u>` line) or be reported as not applicable. A DD must never contradict an
  accepted ADR; report any conflict to the user and do not write the conflicting DD.
- **Suggest new ADRs** in the report for decisions important enough to warrant one: hard to
  reverse, affecting several units, choosing between technologies/frameworks, or with significant
  trade-offs. Give a proposed title and one-line rationale per suggestion. Do **not** create ADR
  files unless the user asks.
- If no ADRs exist, state so in the report.

## Diagrams

- All diagrams are **PlantUML**; never Mermaid. Sources (`.puml`) only in `docs/sdd/diagrams/`,
  never inlined in markdown. Render with
  `bash <skill-dir>/../_shared/scripts/render-diagrams.sh docs/sdd/diagrams`.
- Markdown embeds the **SVG** with a relative link and links the source below it:
  `![Container diagram](../diagrams/container-diagram.svg)` +
  `Source: [diagrams/container-diagram.puml](../diagrams/container-diagram.puml)`
  (adjust the relative path to the file's depth).
- After every diagram change, re-render and verify every `.puml` has an up-to-date `.svg` and the
  render produced no errors. Delete the `.svg` together with a removed `.puml`.
- §1.2 links (does not copy) the SRS context diagram: `../srs/diagrams/context-diagram.svg`.

## Workflow

1. **Detect mode.** If `docs/sdd/00-introduction.md` exists → *update mode*, else *create mode*.
2. **Read** `references/structure.md`, `references/conventions.md`,
   `references/id-conventions.md`.
3. **Read input:** the whole SRS (note its version, requirement IDs, use cases with scenarios
   and flows, IF-IDs, actors, constraints in 3.12), the user stories and the ADRs.
4. **Update mode only:** read the whole existing SDD; determine status, version, highest DD/SIC/IF
   numbers (including deleted), existing sort prefixes, and the SRS version it was based on.
   Determine what changed in the SRS/stories/ADRs since then; ask the user if unclear.
5. **Ask** the user about anything that is needed but not decided by the input (e.g. frontend
   framework, hosting/deployment, authentication mechanism, API style). In create mode, ask
   before writing if the containers cannot be derived.
6. **Write/merge** using the `templates/`: clauses 1–3, 4.1 (container diagram + units),
   4.2 (one folder per use case, a single file for one diagram or one file per diagram; flows combined where possible), 4.3, 5, 7.
   Apply "Do not repeat the SRS" throughout.
7. **Render diagrams** and fix any PlantUML error.
8. **Regenerate traceability** (`06-requirements-traceability.md`): table A — every SRS
   requirement and use case → DD/SIC/4.2.x that addresses it; table B — every DD/SIC → SRS
   requirements (or `System implementation`). Every SRS requirement must be allocated; report
   unallocated ones to the user (design-irrelevant requirements, e.g. training, may be marked
   "Not allocated – no design impact").
9. **Update `00-introduction.md`:** version (draft `0.x`; baselined: bump minor per update),
   the SRS version it is based on, change history entry (date, version, summary, added/changed/
   deleted IDs), TOC including the 4.2.x use case files/folders and 4.2.x.y flow files in sort order.
10. **Self-check** with `references/quality-checklist.md`; fix problems, report remaining ones.
11. **Report** to the user: files created/changed, IDs added/changed/deleted, unallocated SRS
    requirements, ADR conflicts, **suggested new ADRs**, and open questions.

## Status transitions

- New SDD starts as `Draft`, version `0.1`.
- Switch to `Baselined` (version `1.0`) **only on explicit user request**.
- In `Baselined` state IDs are frozen — see `references/id-conventions.md`.
