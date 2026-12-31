# Combining requirements into tests

Goal: as few tests as sensible, each a coherent, executable test script. Never one test per
requirement unless a requirement really stands alone.

Combine requirements into one test when (TMap test script criteria):

1. They belong to the same use case or flow (all UC02 requirements → one "Add song" test).
2. They use the same initial situation (same data set, same system state).
3. They need the same time-consuming preparatory actions.
4. They concern the same special situation (e.g. all error handling of the REST interface).
5. There is a time dependency within a flow (create → update → delete: a Data Cycle Test naturally
   combines persistence, update and delete requirements). The dependency lives inside the steps of
   one test case, or is captured in a data set; never let one test case depend on another.
6. They use the same technique on the same test object (all syntactic field checks of one screen).

Keep separate when:

- Techniques need fundamentally different setups (Real Life Test load runs vs. functional tests).
- A test would exceed roughly 10–12 test cases or become hard to execute in one session; then split
  by flow (success vs. error handling).
- Fault paths: one invalid situation per test case (avoid masking), but many fault-path test cases
  may live in one test.

Fixed rule: all requirements with test method Inspection go into the single checklist test (last
test). A requirement with Inspection plus another method appears in the checklist test **and** in
a functional test.

Grouping test cases into one test does **not** make them sequential: every test case starts from
its own data set (see SKILL.md, Prerequisites).

Every requirement must be covered by at least one test case in at least one test.
