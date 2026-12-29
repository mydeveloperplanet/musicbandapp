# Software Design Description — Music Band App

| Field | Value |
|---|---|
| Document | SDD-MBA |
| Standard | J-STD-016-1995, Annex G.2.4 |
| Status | Draft |
| Version | 0.3 |
| Date | 2026-12-29 |
| Based on | SRS-MBA version 0.4 |

## Table of contents

1. [Scope](01-scope.md)
2. [Referenced documents](02-referenced-documents.md)
3. [Software item-wide design decisions](03-design-decisions.md)
4. Software item architectural design
   - [4.1 Software item components](04-architectural-design/4.1-software-item-components.md)
   - [4.2 Concept of execution](04-architectural-design/4.2-concept-of-execution/000-introduction.md)
     - [4.2.1 UC02 View repertoire](04-architectural-design/4.2-concept-of-execution/010-UC02-view-repertoire/010-view-repertoire.md)
     - [4.2.2 UC01 Add song](04-architectural-design/4.2-concept-of-execution/020-UC01-add-song/010-add-song.md)
     - [4.2.3 UC03 Edit song](04-architectural-design/4.2-concept-of-execution/030-UC03-edit-song/010-edit-song.md)
     - [4.2.4 UC04 Manage labels](04-architectural-design/4.2-concept-of-execution/040-UC04-manage-labels/000-introduction.md)
       - [4.2.4.1 List, create and rename labels](04-architectural-design/4.2-concept-of-execution/040-UC04-manage-labels/010-list-create-rename-labels.md)
       - [4.2.4.2 Delete label](04-architectural-design/4.2-concept-of-execution/040-UC04-manage-labels/020-delete-label.md)
   - [4.3 Interface design](04-architectural-design/4.3-interface-design.md)
5. [Software item detailed design](05-detailed-design.md)
6. [Requirements traceability](06-requirements-traceability.md)
7. [Notes](07-notes.md)

## Change history

| Version | Date | Status | Summary |
|---|---|---|---|
| 0.3 | 2026-12-29 | Draft | Aligned with SRS 0.4; no design changes |
| 0.2 | 2026-12-28 | Draft | API contract decisions (former DD_005–DD_010) moved to the OpenAPI specification; DDs renumbered |
| 0.1 | 2026-12-28 | Draft | Initial version based on SRS 0.3 |
