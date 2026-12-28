# Software Requirements Specification — Music Band App

| Field | Value |
|---|---|
| Document | SRS-MBA |
| Standard | J-STD-016-1995, Annex F.2.4 |
| Status | Draft |
| Version | 0.3 |
| Date | 2026-12-28 |

## Table of contents

1. [Scope](01-scope.md)
2. [Referenced documents](02-referenced-documents.md)
3. Requirements
   - [3.1 Required states and modes](03-requirements/3.01-states-and-modes.md)
   - [3.2 Capability requirements](03-requirements/3.02-capabilities/000-introduction.md)
   - [3.3 External interface requirements](03-requirements/3.03-external-interfaces.md)
   - [3.4 Internal interface requirements](03-requirements/3.04-internal-interfaces.md)
   - [3.5 Internal data requirements](03-requirements/3.05-internal-data.md)
   - [3.6 Adaptation requirements](03-requirements/3.06-adaptation.md)
   - [3.7 Safety requirements](03-requirements/3.07-safety.md)
   - [3.8 Security and privacy protection requirements](03-requirements/3.08-security-and-privacy.md)
   - [3.9 Software item environment requirements](03-requirements/3.09-environment.md)
   - [3.10 Computer resource requirements](03-requirements/3.10-computer-resources.md)
   - [3.11 Software quality factors](03-requirements/3.11-quality-factors.md)
   - [3.12 Design and implementation constraints](03-requirements/3.12-design-and-implementation-constraints.md)
   - [3.13 Personnel-related requirements](03-requirements/3.13-personnel.md)
   - [3.14 Training-related requirements](03-requirements/3.14-training.md)
   - [3.15 Logistics-related requirements](03-requirements/3.15-logistics.md)
   - [3.16 Other requirements](03-requirements/3.16-other.md)
   - [3.17 Packaging requirements](03-requirements/3.17-packaging.md)
   - [3.18 Precedence and criticality of requirements](03-requirements/3.18-precedence-and-criticality.md)
4. [Qualification provisions](04-qualification-provisions.md)
5. [Requirements traceability](05-requirements-traceability.md)
6. [Notes](06-notes.md)

## Use case index (sort order)

| § | UC | Name |
|---|---|---|
| 3.2.1 | UC02 | [View repertoire](03-requirements/3.02-capabilities/010-UC02-view-repertoire.md) |
| 3.2.2 | UC01 | [Add song](03-requirements/3.02-capabilities/020-UC01-add-song.md) |
| 3.2.3 | UC03 | [Edit song](03-requirements/3.02-capabilities/030-UC03-edit-song.md) |
| 3.2.4 | UC04 | [Manage labels](03-requirements/3.02-capabilities/040-UC04-manage-labels.md) |

## Change history

| Version | Date | Status | Summary | Added | Changed | Deleted |
|---|---|---|---|---|---|---|
| 0.3 | 2026-12-28 | Draft | Use case requirements added | SRS.UC02_001–SRS.UC02_004, SRS.UC01_001–SRS.UC01_006, SRS.UC03_001–SRS.UC03_006, SRS.UC04_001–SRS.UC04_007 | UC03: flow "Song no longer exists" removed (songs cannot be deleted); UC04: only unused labels can be deleted, flow I "Label in use" added; all requirements reworded from "the software" to "the system"; UC02 trigger/steps: "opens the Music Band App"; UC02 songs sorted by title, then artist; UC04 flow "Invalid name" removed and flows re-lettered; draft renumbering after removing "Removed label remains available" (UC03) and "Reject invalid label name" (UC04) | – |
| 0.2 | 2026-12-28 | Draft | Use cases added | UC01, UC02, UC03, UC04 | Use case model; UC01/UC03 merged into one scenario each, labels only selected (created in UC04) | – |
| 0.1 | 2026-12-28 | Draft | Initial skeleton: scope, system context, general requirements | IF-01, SRS.EI_001, SRS.ID_001, SRS.SP_001, SRS.EN_001, SRS.EN_002, SRS.QF_001, SRS.DC_001–SRS.DC_006, SRS.PR_001, SRS.OR_001, SRS.OR_002 | – | – |
