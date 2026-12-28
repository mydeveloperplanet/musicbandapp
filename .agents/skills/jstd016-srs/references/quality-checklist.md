# Self-check (J-STD-016 Annex L, item 9 "Software item requirements")

Run after every create/update. Fix what you can; report the rest to the user (never as open issues in the SRS).

| # | Criterion (Annex L) | Check |
|---|---|---|
| a | Contains all applicable information in F.2.4 | Every file of the layout exists; every subclause has content or an explicit "no requirements"/"Not applicable" statement. |
| b | Meets SOW, if applicable | Customer constraints from the input are reflected (3.12, 3.16). |
| d | Understandable | Readable by customer and developers; terms defined in `06-notes.md`; no unexplained acronyms. |
| e | Internally consistent | No contradictions; one term = one meaning; one concept = one name; no duplicate requirements. |
| g | Covers allocated requirements | Every input statement is covered by ≥1 use case/requirement or reported to the user as rejected/deferred with reason. If an HLR document exists, every HLR item traces to ≥1 requirement in `05`. |
| h | Feasible | No requirement violates known principles or is impossible to implement. |
| i | Testable | Every requirement has an objective, feasible test; no vague words ("fast", "user-friendly", "etc.", "as appropriate") without a quantification. |

Additional checks:

- Every requirement uses "shall" and has a unique ID, a short title, a description, at least one rationale and a test method in full words (Demonstration/Test/Analysis/Inspection/Special).
- The software is called "the system" everywhere (product name when an actor opens it); no "the software", "the application" or "the app" outside fixed J-STD-016 terms.
- Every requirement uses the plain-text block format (heading, description, `Rationale:`, `Test method:`), never a table.
- The `Reference:` line is present on every requirement if an HLR document exists, and absent on all requirements if not; it refers only to HLR items.
- No design decisions stated as requirements (unless mandated by the customer → 3.12).
- Every use case has ID, name, goal, primary/secondary actors, trigger, preconditions, success and failed postconditions (all in the use case table), ≥1 main success scenario and an "Alternative and error flows" section; all scenarios lettered `A`, `B`, …. Scenarios are high level and use "the system".
- Scenario steps are numbered; alternative/error flow steps are numbered after their branch step (`A.3.1`, or `A.3.a.1` for several branches), have no "Branches from" or "Ends:" line, and the last step states how the flow ends or where it continues. Error situations handled the same way are combined into one flow.
- Use case requirements, if requested, are derived from and consistent with the scenarios.
- Requirements are at capability level: no exact message texts, field formats, character limits, value ranges, UI placement or per-endpoint API details; common behaviour is stated once as a general requirement.
- IDs comply with `id-conventions.md`; in `Baselined` state no ID was renumbered or reused.
- `04` lists every requirement exactly once; `05` does too if an HLR exists (otherwise it states "Not applicable"); deleted IDs marked.
- §1.2 contains only a short description and the system context (diagram + reference to 3.2 Actors); no actor table.
- The SRS contains no conventions file or section (no `3.00-conventions.md`).
- The 3.2 overview has the unnumbered sections Use Case Model, Actors and Services, before 3.2.1.
- Every actor appears in the context diagram, the use case model diagram and the Actors table, and vice versa.
- Every active use case appears in the use case model diagram and in Services, and vice versa.
- The context diagram has no legend, no element descriptions, and `Rel` labels contain only the IF ID.
- Every actor–system `Rel` in the context diagram has an `IF-<nn>` ID; every IF appears in the 3.2 Actors table, in 3.3.1 and as its own 3.3.x subclause, and vice versa.
- No PlantUML is inlined in markdown; every `diagrams/*.puml` has a rendered, up-to-date `.svg`, and markdown embeds the `.svg`.
- `00-introduction.md` version, status, change history (no Added/Changed/Deleted columns, one-sentence summary) and TOC are up to date; there is no use case index.
