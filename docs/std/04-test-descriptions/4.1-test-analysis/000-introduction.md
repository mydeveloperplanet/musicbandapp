# 4 Test descriptions

## 4.1 Test analysis

The tests are designed according to TMap NEXT. For every SRS requirement (the test basis) a
coverage type and a test design technique are selected. The technique derives test situations,
which are combined into logical test cases and elaborated into physical test cases with an
initial situation, actions and predicted results (clause 4.2).

The requirements are grouped per ISO/IEC 25010:2023 quality characteristic (4.1.1–4.1.9).

Techniques used in this STD:

| Technique | Coverage type | Used for |
|---|---|---|
| Use Case Test | Checklist; right paths | Use case flows, cancel flows, environment and user interface demonstrations |
| Syntactic Test | Checklist + boundary value analysis; right paths / fault paths | Mandatory fields and input validation of songs |
| Semantic Test | Modified condition/decision coverage; right paths / fault paths | Uniqueness rules for songs and labels, failure handling |
| Decision Table Test | Multiple condition coverage | Deleting a label (confirmed × in use) |
| Data Combination Test | Equivalence classes + boundary value analysis | Sort orders of songs and labels |
| Data Cycle Test | CRUD | Label life cycle, labels of songs, persistence |
| Real Life Test | Load profiles | Simultaneous users |
| Checklist | Checklist | Requirements qualified by inspection |

The detailed validation rules for song and label input (lengths, formats, ranges) are taken from
the OpenAPI specification when the tests are written. Surrounding spaces in artist, title and
label names are trimmed before validation and before the uniqueness checks.

Requirements qualified by inspection are covered with the technique Checklist in one separate
checklist test.
