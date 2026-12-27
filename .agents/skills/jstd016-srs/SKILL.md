---
name: jstd016-srs
description: Creates or incrementally updates a Software Requirements Specification (SRS) conforming to J-STD-016-1995 Annex F.2.4, split into one markdown file per clause/subclause and one file per use case, under docs/srs/. Use when the user asks to "write an SRS", "create a software requirements specification", "update the SRS", "J-STD-016", "add requirements from interview notes", or provides customer interview notes, high-level customer requirements, or grill-me answers that must be turned into a formal SRS.
---

# J-STD-016 Software Requirements Specification

Produce and maintain an SRS following J-STD-016-1995, Annex F.2.4. The SRS is written
**incrementally**: each run either creates a new SRS or merges new input into the existing one.

Supporting files (read them when indicated):

- `references/structure.md` – the F.2.4 outline and what each (sub)clause shall contain
- `references/conventions.md` – writing conventions for requirements and use cases (used by the
  skill; **never** written into the SRS)
- `references/id-conventions.md` – requirement IDs, use case numbering, sort order, ID stability
- `references/interface-checklist.md` – topics for interfaces and data (F.2.4 3.3.x a–g)
- `references/quality-checklist.md` – Annex L evaluation criteria for the self-check
- `templates/` – one template per output file (`templates/context-diagram.puml` and
  `templates/use-case-model.puml` for the diagrams, `templates/requirement-block.md` for the
  requirement block format)
- `../_shared/scripts/render-diagrams.sh` – shared by the J-STD-016 skills; renders all `docs/srs/diagrams/*.puml` to SVG with the bundled
  `../_shared/scripts/plantuml.jar` (needs only Java, no internet)

## Inputs

Accept any combination of:

1. Customer interview notes
2. High-level customer requirements (if they exist)
3. Grill-me answer markdowns
4. User stories (e.g. `docs/stories/*.md`), including their refinements, acceptance criteria and
   "Software design" sections
5. Answers the user gives in the conversation

Look for them in `docs/` (and any path the user gives). If none are found, ask for their paths.
Design information in user stories (technology stack, libraries, tools) goes to 3.12 as
constraints; storage details (tables, columns) are design and are omitted.
Never invent requirements: anything unclear, contradictory or missing is asked as a
question to the user in the conversation (or listed in the final report) and left out of the SRS
until answered. **Never add open issues to the SRS** (no open issues section in `06-notes.md`
or anywhere else). Interview notes, grill-me answers, user
stories and conversation answers are working input only: they are **never**
listed in `02-referenced-documents.md` and never referenced anywhere in the SRS. Only a customer
high-level requirements document (HLR), if it exists, is recorded in `02` with a source ID
(e.g. `HLR-01`) and used for traceability.

## Output layout (`docs/srs/`)

```
00-introduction.md                   identification, status, version, change history, TOC, use case index
01-scope.md                          1.1 Identification, 1.2 System overview, 1.3 Document overview
02-referenced-documents.md
03-requirements/
  3.01-states-and-modes.md
  3.02-capabilities/
    000-introduction.md              3.2 intro + unnumbered sections: Use Case Model, Actors, Services
    <sort>-UC<nn>-<kebab-name>.md    one file per use case (3.2.x)
  3.03-external-interfaces.md
  3.04-internal-interfaces.md
  3.05-internal-data.md
  3.06-adaptation.md
  3.07-safety.md
  3.08-security-and-privacy.md
  3.09-environment.md
  3.10-computer-resources.md
  3.11-quality-factors.md
  3.12-design-and-implementation-constraints.md
  3.13-personnel.md
  3.14-training.md
  3.15-logistics.md
  3.16-other.md
  3.17-packaging.md
  3.18-precedence-and-criticality.md
04-qualification-provisions.md       requirement → test method matrix
05-requirements-traceability.md      HLR ↔ requirement, both directions (if HLR exists)
06-notes.md                          glossary, acronyms, assumptions
diagrams/
  context-diagram.puml               C4 system context diagram source
  context-diagram.svg                rendered diagram, embedded in 01-scope.md
  use-case-model.puml                PlantUML use case diagram source
  use-case-model.svg                 rendered diagram, embedded in 3.02-capabilities/000-introduction.md
```

The SRS contains **no conventions file or section**. The writing conventions in
`references/conventions.md` are applied by the skill but never copied into the SRS.

## System overview (1.2)

§1.2 contains **only**: a short description of the system and its purpose (2–4 sentences) and
the subsection "System context" with the context diagram and a reference to the actor table in
3.2 (Actors). Users,
organizations, history, operating sites and other background information are **not** written.

## Capability overview (3.2)

J-STD-016 paragraph numbering is never changed. The use case model, actors and services are
placed in the introduction of 3.2 (`3.02-capabilities/000-introduction.md`) as **unnumbered** sections
before the first use case (3.2.1), so use case subclause numbers are not shifted:

- **Use Case Model** – the rendered use case diagram (`diagrams/use-case-model.svg`) with a link
  to its source.
- **Actors** – table: actor, description, interface (link to the `IF-<nn>` subclause in 3.3).
  This is the only actor table in the SRS.
- **Services** – a list of all active use cases in sort order: name (linked to its file) and a
  short description (1–2 sentences) of what the actor achieves.

If no use cases are specified yet, the diagram shows only the actors and the system boundary,
and Services states that no use cases are specified yet.

## Diagrams

- All diagrams are **PlantUML**; never use Mermaid.
- PlantUML sources (`.puml`) are stored **only** in `docs/srs/diagrams/`; never inline them in
  markdown. Each source is rendered to an `.svg` with the same base name in the same directory:
  `bash <skill-dir>/../_shared/scripts/render-diagrams.sh docs/srs/diagrams`.
- Markdown embeds the **SVG** with a relative image link and links the source below it:
  `![System context diagram](diagrams/context-diagram.svg)` +
  `Source: [diagrams/context-diagram.puml](diagrams/context-diagram.puml)`.
- After every diagram change, re-render, and verify that every `.puml` has an up-to-date `.svg`
  and that the render produced no errors.
- The system context diagram is a **C4 context diagram** (`!include <C4/C4_Context>`, the
  stdlib include, so no internet access is needed), based on `templates/context-diagram.puml`
  and shown in `01-scope.md` §1.2 under "System context".
- The context diagram contains **only the system and its actors** (`Person` and, if any,
  external systems the users or the software interact with as actors) plus `Rel` arrows; no legend
  (never use `SHOW_LEGEND()`). Databases, servers, frameworks and other implementation or infrastructure
  elements (e.g. PostgreSQL) are **not** actors and never appear in it; they belong in 3.10/3.12.
- **Keep the diagram simple:** elements have only a name — no descriptions (`Person(id, "Name")`,
  `System(id, "Name")`), and every `Rel` is labelled with only its interface ID (`Rel(a, b, "IF-01")`),
  no description or technology. Descriptions belong in the actor table and in 3.3.
- **Every `Rel` between an actor and the system is an interface** with a unique identifier
  `IF-<nn>`. Each IF is
  listed in 3.3.1 and specified in its own 3.3.x subclause titled `IF-<nn> — <name>`.
- Below the diagram, reference the actor table in 3.2 (Actors); its interface column links to
  the IF subclause in `03-requirements/3.03-external-interfaces.md`.
- The **use case model diagram** is a PlantUML use case diagram based on
  `templates/use-case-model.puml`: actors (same names as in the context diagram), a
  `rectangle` system boundary named after the system, and every active use case labelled
  `UC<nn> <Name>`, with actor–use case associations only. No descriptions, no notes, no legend.
  Update and re-render it whenever an actor or use case is added, renamed or deleted.
- Other diagrams (e.g. 3.3.1 interface diagram) follow the same `.puml` → `.svg` rule.

## Draft scope

The user may ask for a partial draft (e.g. "only the context diagram and general information").
Then: fill clause 1, 2, 6 and the general (non-functional) clauses from the available input; in
`3.02-capabilities/000-introduction.md` state that no use cases are specified yet; name the candidate use cases
in the report to the user (not in the SRS); do not create use case files. All clause files are still created.
If the scope is unclear, ask before writing.

## Workflow

1. **Detect mode.** If `docs/srs/00-introduction.md` exists → *update mode*, else *create mode*.
   In create mode, if the input does not answer them, first ask the user about: users and
   roles, authentication, client platform (web/mobile), number of users, hosting, offline use,
   mandated technology stack, and the desired draft scope (see "Draft scope").
2. **Read** `references/structure.md`, `references/conventions.md` and
   `references/id-conventions.md`.
3. **Update mode only:** read the whole existing SRS. Determine status (`Draft`/`Baselined`),
   version, the highest number per ID prefix (including deleted IDs), the highest UC number,
   and existing sort prefixes. Ask the user which input is new or changed if this is not
   clear, so only new or changed input is processed.
4. **Analyse input.** Extract candidate statements; classify each into a clause (3.1–3.18) or a
   use case. Group functional behaviour into use cases (one user goal per use case). Separate
   requirements (conditions for acceptance) from design (leave to developer) – omit design.
5. **Write/merge** using the `templates/`. Each use case follows `templates/use-case.md` and
   the use case rules in `references/conventions.md`: a table with ID, name, status, goal,
   primary and secondary actors, trigger, states/modes, preconditions, success and failed
   postconditions; all scenarios lettered `A`, `B`, … (main scenarios first) at a high level of
   detail using "the system"; one section "Alternative and error flows" whose steps are
   numbered after their branch step (`A.3.1`, or `A.3.a.1`/`A.3.b.1` for several branches),
   ending in the last step (no "Ends:" line); error situations handled the same way combined
   into one flow. **Do not write use case
   requirements** unless the user explicitly asks for them; then derive them from the scenarios
   at capability level (see "Level of detail of requirements" in `references/conventions.md`):
   no message texts, formats, limits or other implementation details. Behaviour common to all
   use cases (e.g. failure handling) becomes one general requirement (3.16), not one per use case. Rules for every requirement (all clauses 3.1–3.17):
   - written as a plain-text block, **never as a table** (see `templates/requirement-block.md`
     and `references/conventions.md`): a `####` heading `<ID> - <title>` (unique ID per
     `references/id-conventions.md`, short descriptive title), the description paragraph, one
     underlined `<u>Rationale:</u>` line per rationale, an underlined `<u>Test method:</u>` line with the method(s) in full words
     (Demonstration, Test, Analysis, Inspection, Special), and an underlined `<u>Reference:</u>` line — **only** if
     a customer high-level requirements document (HLR) exists; otherwise omit that line
     entirely. Interview notes, grill-me answers and user stories are never references.
   - the description is one testable statement using **"shall"**; quantify (response times,
     capacities, ranges)
   - use cases also cover alternative flows, error handling and out-of-bounds input
   - a (sub)clause with no requirements states: *"This subclause has no requirements."* or
     *"Not applicable."* — never leave it empty or delete the file
   - a requirement fitting several subclauses is stated once and referenced elsewhere
   - interface characteristics of external entities are written as assumptions or
     "When <entity> does X, the software shall …", never as requirements on that entity
6. **Render diagrams:** run `../_shared/scripts/render-diagrams.sh` whenever a `.puml` was created or
   changed; fix any PlantUML error.
7. **Regenerate matrices:** `04-qualification-provisions.md` must list every requirement
   (deleted ones marked). `05-requirements-traceability.md` traces requirements ↔ HLR items in
   both directions if an HLR document exists; otherwise it states "Not applicable — no
   higher-level requirements document exists." Every input statement is either covered by a
   use case/requirement or reported to the user as rejected/deferred with a reason (not written in the SRS).
8. **Update the 3.2 overview:** Use Case Model diagram, Actors table and Services list match the
   use case files and the context diagram.
9. **Update `00-introduction.md`:** version (draft: `0.x`; baselined: bump minor per update), change
   history entry (date, version, summary, added/changed/deleted IDs), TOC and use case index in
   sort order.
10. **Self-check** with `references/quality-checklist.md`; fix problems, report remaining ones to
   the user.
11. **Report** to the user: files created/changed, IDs added/changed/deleted, remaining
   problems, rejected/deferred input and questions.

## Status transitions

- New SRS starts as `Draft`, version `0.1`.
- Switch to `Baselined` (version `1.0`) **only on explicit user request**.
- In `Baselined` state IDs are frozen — see `references/id-conventions.md`.
