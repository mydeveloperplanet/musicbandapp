# SDD structure (J-STD-016-1995, Annex G.2.4, as applied by this skill)

Paragraph numbering of G.2.4 is never changed. Clause content is deliberately kept lightweight.

| Clause | File | Contents |
|---|---|---|
| — | `00-introduction.md` | Document identification, status, version, SRS version it is based on, TOC, change history. |
| 1.1 Identification | `01-scope.md` | Full identification of the system and software: name, abbreviation, version/release. |
| 1.2 System overview | `01-scope.md` | 2–4 sentences: purpose of the system and the software; link to the SRS context diagram and the SRS. No history, organisations or sites. |
| 1.3 Document overview | `01-scope.md` | Purpose and contents of the SDD; security/privacy considerations of the document. |
| 2 Referenced documents | `02-referenced-documents.md` | Number, title, revision, date and source of every referenced document: the SRS, ADRs, external standards (e.g. J-STD-016, C4). |
| 3 Software item-wide design decisions | `03-design-decisions.md` | DD blocks: behavioural design and decisions affecting the selection and design of units — input/output and interfaces (a), behaviour/error handling approach (b), how data appears to the user (c), approach to safety/security/privacy (d, separate subsection), other approaches: flexibility, availability, maintainability, technology stack, schema management by Liquibase (e). Indicate state/mode dependency where applicable. If no decisions: state so. |
| 4 Software item architectural design | `04-architectural-design/` | — |
| 4.1 Software item components | `4.1-software-item-components.md` | C4 container diagram (static relationships); SIC blocks: identifier, responsibility, allocated SRS requirements (4.1 c). Technology is stated in the design decisions; development type (4.1 d) is omitted. Resource utilization (4.1 e) and program library (4.1 f) only if the SRS requires them. |
| 4.2 Concept of execution | `4.2-concept-of-execution/` | Dynamic relationships between the units: one folder per use case (single file without 4.2.x.y for one diagram, else one file per diagram), flows combined where possible; exception handling, concurrency and state transitions only where relevant. |
| 4.3 Interface design | `4.3-interface-design.md` | No tables. 4.3.1 short paragraph identifying the interfaces with a reference to the container diagram; 4.3.x per interface an IF block (interfacing entities, reference) describing type, communication method/protocol and, for REST, a table of the main resources (base paths only); detailed contract in the OpenAPI specification. External entity characteristics stated as assumptions or "When X does …, SIC_NNN will …". |
| 5 Software item detailed design | `05-detailed-design.md` | Default: no unit requires a detailed design. 5.x only on request or clear need. |
| 6 Requirements traceability | `06-requirements-traceability.md` | (a) SIC/DD → SRS requirements; (b) SRS requirements → SIC/DD/4.2.x. |
| 7 Notes | `07-notes.md` | Glossary, acronyms, background needed to understand the design. No open issues. |

Not used: Annexes (A) unless the user asks; database design (owned by Liquibase scripts).

General: the SDD never repeats SRS functionality; it describes how the design realises it and refers to SRS IDs. Implementation details (data formats, fields, status codes, names in code or database) are left to the implementation.
