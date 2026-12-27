# TMap NEXT test design (summary of chapter 14, in English)

## Core concepts

- **Test design technique**: a standardised method to derive test cases from a test basis that
  achieve a certain coverage.
- **Test basis**: the information the tests are derived from (here: SRS, optionally SDD).
- **Coverage type**: the form in which the coverage of the situations derivable from the test
  basis is expressed (paths, decision points, equivalence classes, …). **Coverage degree**: the
  percentage of the situations defined by the coverage type that is covered; using a coverage type
  implies aiming at 100 %.
- **Basic technique**: the way test situations are derived for a coverage type.
- **Test situation**: an isolated condition under which the test object shows specific behaviour.
  Every test situation occurs in at least one test case.
- **Logical test case**: describes in logical terms which test situations are covered; one logical
  test case covers one or more test situations.
- **Physical test case**: concrete elaboration of a logical test case with values for all input
  and environment settings: initial situation, actions, predicted result.
- **Test script**: groups physical test cases for efficient execution (here: one test file).
- Generic steps: 1 identify test situations, 2 create logical test cases, 3 create physical test
  cases, 4 establish starting point (initial situation), 5 assemble test script.

## Coverage types

| Coverage type | Description | Variation in strength |
|---|---|---|
| Paths | Variations in process flow as combinations of paths; needs a flow with decision points | test depth level N (TDL-1, TDL-2 …) |
| Decision points | Possibilities within a decision point to reach TRUE/FALSE | condition/decision, modified condition/decision (MC/DC), multiple condition |
| Equivalence classes | Value range split into classes with different behaviour; at least one value per class | – |
| Pairwise testing | All combinations of every two parameters | N-wise |
| Orthogonal arrays | Balanced pairwise | strength N |
| Boundary value analysis | Boundary plus value directly above and below (light: boundary + value in other class) | 2 or 3 values |
| CRUD | Create, Read, Update, Delete on all entities | – (heavier: Read by all functions after each Update) |
| Operational profiles | Realistic statistical sequence of transactions | – |
| Load profiles | Realistic load in users/transactions | – |
| Right paths / fault paths | Valid path and fault path per defined error handling; one invalid situation per test case | only right or only fault paths |
| Checklist | Unstructured list; every item tested directly by at least one test case | – |

MC/DC: N conditions → normally N+1 test situations; neutral value for AND = 1, for OR = 0.
Derive with the 6-step plan (table, rows per condition, dots, diagonal 1/0, neutral values,
remove duplicates). "IF A THEN B" (implication) = NOT A OR B.

## Test design techniques (TMap table 14.3)

| Technique | Coverage types / basic techniques | Test basis | Quality attribute |
|---|---|---|---|
| Decision Table Test (DTT) | Multiple condition coverage | Conditions or decision tables | Detailed functionality |
| Data Combination Test (DCT) | Equivalence classes + multiple condition coverage or pairwise | Any test basis | Functionality (overall and detailed) |
| Elementary Comparison Test (ECT) | Modified condition/decision coverage | Structured specs, pseudo code | Detailed functionality |
| Error Guessing (EG) | – | Any | Various |
| Exploratory Testing (ET) | Various, chosen by tester | Any | Various |
| Data Cycle Test (DCyT) | CRUD + decision coverage (integrity rules) | CRUD matrix, integrity rules | Overall functionality, connectivity, suitability |
| Process Cycle Test (PCT) | Paths, test depth level 2 | Structured business/work process description | Suitability |
| Real Life Test (RLT) | Statistically responsible simulation | Operational/load profiles | Usability, connectivity, performance |
| Semantic Test (SEM) | Modified condition/decision coverage | Input/output specs, business rules | Functionality / validation |
| Syntactic Test (SYN) | Checklist | Input/output specs, attribute descriptions | Functionality / validation, user-friendliness |
| Use Case Test (UCT) | Checklist (variations: paths, MC/DC, pairwise) | Use cases | Suitability, usability, user-friendliness |
| Checklist | Checklist | Any list (Inspection requirements) | Various |

## Selection guide for SRS requirements

| Requirement kind | Technique | Coverage type |
|---|---|---|
| Use case scenario / alternative / error flow | Use Case Test | Checklist (Paths TDL-2 if the flow has loops/many branches) |
| Business rule with combined conditions (uniqueness, allowed when …) | Semantic Test | MC/DC |
| Decision with few conditions where all combinations matter | Decision Table Test | Multiple condition coverage |
| Field validation (mandatory, length, format, allowed values) | Syntactic Test | Checklist + boundary value analysis |
| Inputs with several parameters and classes | Data Combination Test | Equivalence classes (+ pairwise) |
| Create/read/update/delete life cycle, persistence across functions | Data Cycle Test | CRUD |
| Error handling (invalid input, status codes) | Semantic/Syntactic Test | Right paths / fault paths |
| Ordering, empty list, counts | Use Case Test or Data Combination Test | Equivalence classes + boundary values |
| Performance, capacity, load | Real Life Test | Load profiles / operational profiles |
| Reliability, availability, recovery | Real Life Test | Operational profiles |
| Security / access (no authentication, isolation) | Semantic Test or Use Case Test | Right paths / fault paths |
| Environment, installation, deployment, configuration (demonstrated) | Use Case Test | Checklist |
| Test method Inspection (code, configuration, documentation) | Checklist | Checklist |
| Not specifiable structurally, complementary | Error Guessing / Exploratory Testing | – (never as the only technique for a requirement) |

Coverage can be strengthened by combining coverage types, e.g. equivalence classes + boundary
value analysis, CRUD + decision points.
