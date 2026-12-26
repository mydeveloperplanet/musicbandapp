<!-- File: 03-requirements/3.02-capabilities/<sort>-UC<nn>-<kebab-name>.md -->
# 3.2.<x> UC<nn> — <Use case name>

| Field | Value |
|---|---|
| ID | UC<nn> |
| Name | <Use case name> |
| Status | Active |
| Goal | <One sentence: the user goal this capability fulfils.> |
| Primary actor | <actor> |
| Secondary actors | <actors / external systems, or "None"> |
| Trigger | <event that starts the use case> |
| States/modes | <applicable states/modes from 3.1, or "all"> |
| Preconditions | <conditions, or "None"> |
| Success postconditions | <state after successful completion> |
| Failed postconditions | <guaranteed state when the use case fails, e.g. no data changed> |

## Main success scenarios

### A – <name>

1. <Actor> …
2. The system …
3. …

<!-- Add B, C, … when the goal can be reached in more than one successful way. -->

## Alternative and error flows

<!-- Alternative/error flows continue the scenario letters after the main scenarios (B, C, …).
     Steps are numbered after the step they branch from: A.3.1, A.3.2, …
     Several flows branching from the same step get an extra letter: A.3.a.1, A.3.b.1, …
     The last step states how the flow ends: "…; the use case ends.", "…; the use case fails."
     or "… and continues with A.4." No "Ends:" line.
     Exception: a flow branching right after the first step of a short main scenario is written
     as a complete scenario repeating that step, numbered 1, 2, …. -->

### B – <name>

A.<n>.1. The <actor/system> …

A.<n>.2. The system …; the use case ends.
