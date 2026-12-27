# ID conventions

## Design decision and component IDs

Design decisions: `SDD.DD_<NNN>` (same style as the SRS requirement IDs). Components:
`SIC_<NNN>` (no `SDD.` prefix). Both three-digit, zero-padded, sequential, starting at `001`. Next number = highest ever used + 1 (including deleted).

| Clause | Content | Prefix | Example |
|---|---|---|---|
| 3 | Software item-wide design decision | `DD` | `SDD.DD_001` |
| 4.1 | Software item component (software unit) | `SIC` | `SIC_001` |

## Component aliases in diagrams

PlantUML aliases cannot contain dots: use `SIC<NNN>` (e.g. `SIC001` for `SIC_001`) as alias in
sequence diagrams (the label shows the ID and name on one line, e.g. `"SIC_001 Web frontend"`) and `sic<NNN>` in the container diagram.

## Interface IDs

- External interfaces reuse the SRS IF-IDs unchanged (`IF-01`, …). Never renumber them in the SDD.
- Internal interfaces (between software units, e.g. backend ↔ database) continue the sequence
  after the highest IF-ID used in the SRS **and** the SDD (e.g. SRS has `IF-01`, so the first
  internal interface is `IF-02`). If the SRS later introduces a new IF-ID that collides with an
  internal SDD interface, renumber the SDD interface (Draft) or delete and re-add it (Baselined)
  and record it in the change history.

## Use case folders, flow files and sort order (4.2)

- Each SRS use case uses the SRS use case number, sort prefix and kebab name:
  SRS `010-UC01-view-song-list.md` → SDD folder `4.2-concept-of-execution/010-UC01-view-song-list/`.
- Every use case is a folder. With one diagram it contains a single file `010-<flow-name>.md`
  holding the 4.2.x subclause (no `000-introduction.md`, no 4.2.x.1).
- With two or more diagrams it contains `000-introduction.md` (subclause 4.2.x) and one file per diagram:
  `<sort>-<flow-name>.md` (subclause 4.2.x.y), sort prefixes in steps of 10
  (e.g. `010-add-song.md`, `020-song-cannot-be-saved.md`).
- The 4.2.x and 4.2.x.y subclause numbers follow sort order and are derived, not identities.
- Diagram files: `sequence-UC<nn>-<flow-name>.puml` with the same kebab name as the markdown file
  (e.g. `sequence-UC02-song-cannot-be-saved.puml`). Never use dots in diagram file names:
  PlantUML cuts the output file name at the last dot.

## ID stability

| Status | Rule |
|---|---|
| `Draft` | DD/SIC IDs may be renumbered/compacted. Record it in the change history. |
| `Baselined` | IDs are frozen. Never renumber, never reuse. |

In `Baselined` state:

- **Added** → next free number.
- **Changed** → same ID; append `*Changed (vX.Y): <reason>*`.
- **Deleted** → keep the block, strike through the description:
  `~~…~~ *Deleted (vX.Y): <reason>*`. The number is never reused.
- **Deleted SRS use case** → keep the 4.2.x file or folder, mark it (or its `000-introduction.md`) `Deleted (vX.Y)`
  at the top.
