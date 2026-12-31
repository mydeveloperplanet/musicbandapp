*** Settings ***
Documentation    STD.T09 - Inspection checklist
...
...              Inspect the code, configuration and documentation for the design constraints.
...
...              Test design technique: Checklist.
...              Requirements: SRS.DC_001, SRS.DC_002, SRS.DC_003, SRS.DC_004, SRS.DC_005,
...              SRS.DC_006, SRS.OR_001.
Metadata         STD    STD.T09

Resource         ../resources/common.resource

Test Tags        STD.T09


*** Test Cases ***
STD.T09 Inspection checklist
    Manual Test    Inspection of code, configuration and documentation by a reviewer.
