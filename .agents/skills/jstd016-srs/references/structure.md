# J-STD-016-1995 Annex F.2.4 — SRS content (normative, as applicable)

General rule for clause 3: specify the characteristics of the software item that are
**conditions for its acceptance**; defer to design what the acquirer leaves to the developer.
Each requirement: project-unique ID, objectively testable, annotated with qualification
method(s) (clause 4) and traceability (clause 5). Empty subclauses shall say so. A requirement
fitting several subclauses is stated once and referenced. The skill's writing conventions
(`conventions.md`) are **not** part of the SRS; no conventions file or section is written.

## 1 Scope → `01-scope.md`
- **1.1 Identification** – system/software identification: number(s), title(s), abbreviation(s), version, release.
- **1.2 System overview** – only a short description of the system and its purpose (2–4 sentences), plus a "System context" subsection with the C4 context diagram (PlantUML source rendered to SVG; system and actors only; every actor–system relation labelled with its `IF-<nn>`, see SKILL.md "Diagrams") and a reference to the actor table in 3.2. No actor table and no other background topics.
- **1.3 Document overview** – purpose and contents of this SRS; security/privacy considerations for its use.

## 2 Referenced documents → `02-referenced-documents.md`
Number, title, revision, date and source of all referenced documents (include the HLR document with its source ID if it exists; interview notes and grill-me answers are never listed).

## 3 Requirements → `03-requirements/`
- **3.1 Required states and modes** – identify and define each state/mode (idle, ready, active, degraded, emergency, backup, training…) if requirements differ per state/mode; otherwise state none are required. If present, correlate requirements to states/modes (table).
- **3.2 Capability requirements** – starts with three **unnumbered** overview sections before the first subclause: *Use Case Model* (PlantUML use case diagram: actors, system boundary, all active use cases), *Actors* (table: actor, description, interface `IF-<nn>`) and *Services* (list of use case names, linked to their files, each with a short description). Then one subclause (here: one file) per capability = use case. Specify required behaviour incl. response times, throughput, timing, sequencing, accuracy, capacities, priorities, continuous operation, allowable deviations; behaviour under unexpected, unallowed or out-of-bounds conditions; error handling; continuity of operations in emergencies. For inputs/outputs consider the topics in `interface-checklist.md`. Each use case contains a table (ID, name, goal, primary/secondary actors, trigger, preconditions, success and failed postconditions), scenarios lettered `A`, `B`, … (main scenarios first) and one section of alternative and error flows whose steps are numbered after their branch step (`A.3.1`, `A.3.a.1`). Requirements are derived from the scenarios only on explicit user request.
- **3.3 External interface requirements** – 3.3.1 interface identification and diagram(s) (project-unique ID, interfacing entities, which side is fixed vs. being developed); 3.3.x per interface the requirements on the software item (checklist a–g). May reference an IRS.
- **3.4 Internal interface requirements** – requirements on interfaces inside the software item, or state they are left to design.
- **3.5 Internal data requirements** – requirements on internal data, databases, data files, or state they are left to design (checklist c, d).
- **3.6 Adaptation requirements** – installation-dependent data and operational parameters that may vary (site config, tax codes, thresholds…).
- **3.7 Safety requirements** – preventing/minimizing unintended hazards to personnel, property, environment; safeguards against inadvertent actions and non-actions.
- **3.8 Security and privacy protection requirements** – security/privacy environment, type and degree of protection, risks to withstand, safeguards, policy, accountability, certification/accreditation criteria.
- **3.9 Software item environment requirements** – hardware and operating system the software must run on.
- **3.10 Computer resource requirements** – 3.10.1 hardware; 3.10.2 hardware resource utilization (max % CPU, memory, I/O, storage, network, with measurement conditions); 3.10.3 required software (OS, DBMS, libraries – nomenclature, version, documentation); 3.10.4 communications (locations, topology, transfer rates, volumes, response times).
- **3.11 Software quality factors** – quantitative requirements on functionality, reliability, maintainability, availability, flexibility, portability, reusability, testability, usability, other.
- **3.12 Design and implementation constraints** – mandated architecture, components, standards, data standards, programming language, flexibility/expandability for growth.
- **3.13 Personnel-related requirements** – number of simultaneous users, built-in help/training, human factors engineering (human limitations, foreseeable errors, critical-error areas, message colour/duration, auditory signals).
- **3.14 Training-related requirements** – training software to be included.
- **3.15 Logistics-related requirements** – system/software maintenance, transport, supply, impact on existing facilities/equipment.
- **3.16 Other requirements** – anything not covered above.
- **3.17 Packaging requirements** – packaging, labelling, handling for delivery.
- **3.18 Precedence and criticality of requirements** – order of precedence, criticality, weights; single out safety/security/privacy-critical requirements; or state all have equal weight.

## 4 Qualification provisions → `04-qualification-provisions.md`
Define the methods and specify, per requirement, the method(s):
Test methods are always written in full words:
- **Demonstration**: observable functional operation, no instrumentation or later analysis.
- **Test**: operation using instrumentation/special test equipment, data collected for analysis.
- **Analysis**: processing of accumulated data from other methods (reduction, interpolation, extrapolation).
- **Inspection**: visual examination of code, documentation, etc.
- **Special**: special tools, techniques, procedures, facilities, acceptance limits (describe).

## 5 Requirements traceability → `05-requirements-traceability.md`
a) each SRS requirement → the higher-level requirement(s)/source(s) it addresses (derived requirements trace to a general source such as "system implementation" or a design decision);
b) each higher-level requirement/source statement → the SRS requirement(s) addressing it; all must be accounted for.
Here the higher level is **only** the customer high-level requirements document(s) (HLR), identified by source ID and section. Interview notes and grill-me answers are not traced here. If no HLR document exists, the clause states "Not applicable — no higher-level requirements document exists."

## 6 Notes → `06-notes.md`
Background, rationale, glossary of terms, alphabetical list of acronyms/abbreviations, assumptions. No open issues are recorded in the SRS.

## A Annexes
Optional, lettered A, B, … ; referenced from the main body. Place in `docs/srs/annex-<letter>-<name>.md` if needed.
