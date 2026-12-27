# Self-check

## Completeness

- [ ] All files of the output layout exist; no file is empty.
- [ ] Every active SRS use case has a 4.2.x file; every SRS scenario and alternative/error flow is
      covered by at least one sequence diagram.
- [ ] Every SRS requirement appears in traceability table B (allocated or "Not allocated – no design impact").
- [ ] Every DD and SIC appears in traceability table A.
- [ ] Every SRS IF-ID appears in 4.3; every `Rel` in the container diagram has an IF-ID specified in 4.3.
- [ ] Every accepted ADR is reflected in a DD (or reported as not applicable).

## Consistency

- [ ] Actor names equal the SRS; container names equal the SIC names; sequence participants are
      only actors and SICs from 4.1.
- [ ] Every `Reference:` ID exists in the SRS (or is `System implementation`).
- [ ] No DD contradicts an accepted ADR, the SRS constraints (3.12) or another DD.
- [ ] `00-introduction.md` TOC, version, SRS version and change history are up to date.
- [ ] Every `.puml` has an up-to-date `.svg`; render produced no errors; no orphaned `.svg`.
- [ ] All relative links resolve.

## Scope and style

- [ ] No database tables/columns, no class- or method-level detail, no code-derived content.
- [ ] Decisions, components and interfaces are plain-text blocks, never tables (REST main resources may be a table: base paths only).
- [ ] No implementation details: no data formats/representations, fields, status codes per endpoint, code or database names.
- [ ] No SRS functionality, rules, messages, sort orders or limits are repeated; SRS IDs are referenced instead.
- [ ] Units have no technology or development type lines; diagram elements show ID + name.
- [ ] 4.2 has no flow index; one folder per use case; with one diagram a single file without 4.2.x.1; flows are combined where readable.
- [ ] No open issues, TODOs or questions in the SDD.
- [ ] No conventions copied into the SDD.
- [ ] Clause 5 contains only units the user agreed need detailed design.
