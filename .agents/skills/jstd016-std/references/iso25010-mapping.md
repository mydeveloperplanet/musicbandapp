# ISO/IEC 25010:2023 characteristics

Fixed list, file names and sort order (always all nine files):

| File | Characteristic | Sub-characteristics | Typical SRS sources |
|---|---|---|---|
| `010-functional-suitability.md` | Functional suitability | completeness, correctness, appropriateness | 3.2 capabilities (use case requirements), 3.5 internal data, 3.4 validation |
| `020-performance-efficiency.md` | Performance efficiency | time behaviour, resource utilization, capacity | 3.10 computer resources, 3.11 performance |
| `030-compatibility.md` | Compatibility | co-existence, interoperability | 3.3 external interfaces, 3.4 internal interfaces |
| `040-interaction-capability.md` | Interaction capability | appropriateness recognizability, learnability, operability, user error protection, user engagement, inclusivity, user assistance, self-descriptiveness | 3.3.2 user interface, 3.13/3.14 personnel/training |
| `050-reliability.md` | Reliability | faultlessness, availability, fault tolerance, recoverability | 3.11 reliability, 3.1 states and modes |
| `060-security.md` | Security | confidentiality, integrity, non-repudiation, accountability, authenticity, resistance | 3.8 security and privacy |
| `070-maintainability.md` | Maintainability | modularity, reusability, analysability, modifiability, testability | 3.11, 3.12 design constraints, 3.10.3 |
| `080-flexibility.md` | Flexibility | adaptability, scalability, installability, replaceability | 3.6 adaptation, 3.9 environment, 3.17 packaging |
| `090-safety.md` | Safety | operational constraint, risk identification, fail safe, hazard warning, safe integration | 3.7 safety |

Allocation rules:

- Allocate by the quality the requirement is about, not by the SRS clause alone (the clause is a
  hint). Example: "backend input validation" → functional suitability (correctness);
  "browser-based UI" → compatibility or flexibility depending on its intent.
- Each requirement in exactly one table. Mention the sub-characteristic only in the explanation
  text below the table if it helps.
- Inferred allocations are reported to the user for review.
