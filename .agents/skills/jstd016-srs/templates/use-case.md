<!-- File: 03-requirements/3.02-capabilities/<sort>-UC<nn>-<kebab-name>.md -->
# 3.2.<x> UC<nn> — <Use case name>

| Field | Value |
|---|---|
| ID | UC<nn> |
| Name | <Use case name> |
| Status | Active |
| Primary actor | <actor> |
| Secondary actors | <actors / external systems, or "None"> |
| Trigger | <event that starts the use case> |
| States/modes | <applicable states/modes from 3.1, or "all"> |

## Goal

<One sentence: the user goal this capability fulfils.>

## Preconditions

- <condition>

## Main success scenarios

### S1 – <name>

1. <Actor> …
2. The software …
3. …

<!-- Add S2, S3, … when the goal can be reached in more than one successful way. -->

## Alternative scenarios

### A1 – <name>

Branches from: S1 step <n>

1. …
2. …

Ends: rejoins S1 at step <m>
<!-- or: Ends: use case fails (see Failed postconditions) -->

## Error and out-of-bounds handling

### E1 – <name>

Branches from: S1 step <n> <!-- or: any step -->

Condition: <invalid input / out-of-bounds value / failure of external entity>

1. The software …

Ends: use case fails (see Failed postconditions)
<!-- or: Ends: rejoins S1 at step <m> -->

## Success postconditions

- <state after successful completion>

## Failed postconditions

- <guaranteed state when the use case fails, e.g. no data changed>

## Requirements

#### SRS.UC<nn>_001 - <Short descriptive title>

The software shall …

<u>Rationale:</u> <rationale 1>

<u>Rationale:</u> <rationale 2>

<u>Test method:</u> Test

<u>Reference:</u> <HLR ID and section — omit this line if no HLR document exists>

#### SRS.UC<nn>_002 - <Short descriptive title>

When <invalid input>, the software shall …

<u>Rationale:</u> <rationale>

<u>Test method:</u> Test, Inspection

## Input/output data

<Optional: data elements/assemblies per references/interface-checklist.md, or reference 3.3/3.5.>
