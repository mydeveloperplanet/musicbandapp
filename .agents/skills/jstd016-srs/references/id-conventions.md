# ID conventions

## Requirement IDs

Format: `SRS.<PREFIX>_<NNN>` — three-digit, zero-padded, sequential per prefix, starting at `001`.

| Clause | Content | Prefix | Example |
|---|---|---|---|
| 3.1 | Required states and modes | `SM` | `SRS.SM_001` |
| 3.2.x | Use case capability | `UC<nn>` | `SRS.UC01_001` |
| 3.3 | External interfaces | `EI` | `SRS.EI_001` |
| 3.4 | Internal interfaces | `II` | `SRS.II_001` |
| 3.5 | Internal data | `ID` | `SRS.ID_001` |
| 3.6 | Adaptation | `AR` | `SRS.AR_001` |
| 3.7 | Safety | `SR` | `SRS.SR_001` |
| 3.8 | Security and privacy protection | `SP` | `SRS.SP_001` |
| 3.9 | Software item environment | `EN` | `SRS.EN_001` |
| 3.10 | Computer resources | `CR` | `SRS.CR_001` |
| 3.11 | Software quality factors | `QF` | `SRS.QF_001` |
| 3.12 | Design and implementation constraints | `DC` | `SRS.DC_001` |
| 3.13 | Personnel-related | `PR` | `SRS.PR_001` |
| 3.14 | Training-related | `TR` | `SRS.TR_001` |
| 3.15 | Logistics-related | `LR` | `SRS.LR_001` |
| 3.16 | Other | `OR` | `SRS.OR_001` |
| 3.17 | Packaging | `PK` | `SRS.PK_001` |

3.18 (precedence and criticality) references existing IDs and defines no new ones.

## Interface IDs

Every interface between an actor and the system gets an interface identifier `IF-<nn>`
(e.g. `IF-01`), two digits, sequential, never reused once baselined. It is assigned in the
context diagram (each actor–system `Rel` is labelled with only its ID), shown in the actor table of
3.2 (Actors), listed in 3.3.1 and used as subclause title in 3.3 (3.3.2, 3.3.3, …). Interfaces with
other external entities (not in the context diagram) continue the same sequence.
Requirements inside an interface subclause remain `SRS.EI_NNN`.

## Use case numbering

- UC numbers are assigned by the skill: `UC01`, `UC02`, … — next number = highest ever used + 1
  (including deleted use cases). Two digits; widen to three only beyond `UC99`.
- A UC number is **permanent** and says nothing about position.

## Sort order

Position is controlled by a separate three-digit **sort prefix** in the file name:

```
010-UC01-register-band.md
015-UC10-verify-email.md     ← UC10 placed between UC01 and UC02
020-UC02-manage-members.md
```

- New SRS: sort prefixes in steps of 10 (`010`, `020`, …).
- Insert between two use cases: pick a free value in between.
- If no free value remains, renumber **only sort prefixes** (steps of 10 again, rename files,
  update index). UC numbers and requirement IDs never change because of re-sorting.
- The use case's 3.2.x subclause number in the document follows sort order and is derived,
  not stored as an identity.

## ID stability

| Status | Rule |
|---|---|
| `Draft` | IDs and UC numbers may be renumbered/compacted (e.g. to close gaps). Record it in the change history. |
| `Baselined` | IDs are frozen. Never renumber, never reuse. |

In `Baselined` state:

- **Added** requirement → next free number for the prefix (highest ever + 1).
- **Changed** requirement → same ID; append `*Changed (vX.Y): <reason>*`.
- **Deleted** requirement → keep the row, strike through the text:
  `~~The software shall …~~ *Deleted (vX.Y): <reason>*`. The number is never reused.
- **Deleted use case** → keep the file, mark the use case `Deleted (vX.Y)` at the top, strike
  through its requirements.
- **Moved** requirement (wrong clause) → delete old ID, add a new ID in the right clause, and
  note `Replaces SRS.XX_NNN` / `Replaced by SRS.YY_NNN`.
