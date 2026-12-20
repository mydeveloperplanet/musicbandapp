---
name: jstd016-srs
description: Creates or incrementally updates a Software Requirements Specification (SRS) conforming to J-STD-016-1995 Annex F.2.4, split into one markdown file per clause/subclause and one file per use case, under docs/srs/. Use when the user asks to "write an SRS", "create a software requirements specification", "update the SRS", "J-STD-016", "add requirements from interview notes", or provides customer interview notes, high-level customer requirements, or grill-me answers that must be turned into a formal SRS.
---

# J-STD-016 Software Requirements Specification

Produce and maintain an SRS following J-STD-016-1995, Annex F.2.4. The SRS is written
**incrementally**: each run either creates a new SRS or merges new input into the existing one.

Supporting files (read them when indicated):

- `references/structure.md` – the F.2.4 outline and what each (sub)clause shall contain
- `references/id-conventions.md` – requirement IDs, use case numbering, sort order, ID stability
- `references/interface-checklist.md` – topics for interfaces and data (F.2.4 3.3.x a–g)
- `references/quality-checklist.md` – Annex L evaluation criteria for the self-check
- `templates/` – one template per output file

## Inputs

Accept any combination of:

1. Customer interview notes
2. High-level customer requirements (if they exist)
3. Grill-me answer markdowns

Look for them in `docs/` (and any path the user gives). If none are found, ask for their paths.
Never invent requirements: anything unclear, contradictory or missing becomes an **open issue**
in `06-notes.md` and, if useful, a question to the user. Interview notes and grill-me answers are working input only: they are **never**
listed in `02-referenced-documents.md` and never referenced anywhere in the SRS. Only a customer
high-level requirements document (HLR), if it exists, is recorded in `02` with a source ID
(e.g. `HLR-01`) and used for traceability.

## Output layout (`docs/srs/`)

```
README.md                            identification, status, version, change history, TOC, use case index
01-scope.md                          1.1 Identification, 1.2 System overview, 1.3 Document overview
02-referenced-documents.md
03-requirements/
  3.00-conventions.md                general conventions of clause 3 (ID scheme, "shall", annotations)
  3.01-states-and-modes.md
  3.02-capabilities/
    README.md                        capability overview, use cases in sort order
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
06-notes.md                          glossary, acronyms, assumptions, open issues
```

## Workflow

1. **Detect mode.** If `docs/srs/README.md` exists → *update mode*, else *create mode*.
2. **Read** `references/structure.md` and `references/id-conventions.md`.
3. **Update mode only:** read the whole existing SRS. Determine status (`Draft`/`Baselined`),
   version, the highest number per ID prefix (including deleted IDs), the highest UC number,
   and existing sort prefixes. Ask the user which input is new or changed if this is not
   clear, so only new or changed input is processed.
4. **Analyse input.** Extract candidate statements; classify each into a clause (3.1–3.18) or a
   use case. Group functional behaviour into use cases (one user goal per use case). Separate
   requirements (conditions for acceptance) from design (leave to developer) – omit design.
5. **Write/merge** using the `templates/`. Each use case contains: ID, name, goal, primary and
   secondary actors, trigger, preconditions, one or more main success scenarios (`S1`, `S2`, …),
   one or more alternative scenarios (`A1`, …), error and out-of-bounds handling (`E1`, …),
   success postconditions and failed postconditions. Steps are numbered per scenario; every
   alternative/error flow states where it branches from (`S1 step 3`) and how it ends
   (`rejoins S1 at step 5` or `use case fails`). Use case requirements are **derived from the
   scenarios**. Rules for every requirement (all clauses 3.1–3.17):
   - written as a block (see `templates/3.00-conventions.md`) with: unique ID per
     `references/id-conventions.md`, short descriptive title, description, one or more
     rationales, test method(s) in full words (Demonstration, Test, Analysis, Inspection,
     Special), and a higher-level reference — **only** if a customer high-level requirements
     document (HLR) exists; otherwise omit that field entirely. Interview notes and grill-me
     answers are never higher-level references.
   - the description is one testable statement using **"shall"**; quantify (response times,
     capacities, ranges)
   - use cases also cover alternative flows, error handling and out-of-bounds input
   - a (sub)clause with no requirements states: *"This subclause has no requirements."* or
     *"Not applicable."* — never leave it empty or delete the file
   - a requirement fitting several subclauses is stated once and referenced elsewhere
   - interface characteristics of external entities are written as assumptions or
     "When <entity> does X, the software shall …", never as requirements on that entity
6. **Regenerate matrices:** `04-qualification-provisions.md` must list every requirement
   (deleted ones marked). `05-requirements-traceability.md` traces requirements ↔ HLR items in
   both directions if an HLR document exists; otherwise it states "Not applicable — no
   higher-level requirements document exists." Every input statement is either covered by a
   use case/requirement or listed as rejected/deferred with a reason in `06-notes.md`.
7. **Update `README.md`:** version (draft: `0.x`; baselined: bump minor per update), change
   history entry (date, version, summary, added/changed/deleted IDs), TOC and use case index in
   sort order.
8. **Self-check** with `references/quality-checklist.md`; fix problems, list remaining ones as
   open issues.
9. **Report** to the user: files created/changed, IDs added/changed/deleted, open issues and
   questions.

## Status transitions

- New SRS starts as `Draft`, version `0.1`.
- Switch to `Baselined` (version `1.0`) **only on explicit user request**.
- In `Baselined` state IDs are frozen — see `references/id-conventions.md`.
