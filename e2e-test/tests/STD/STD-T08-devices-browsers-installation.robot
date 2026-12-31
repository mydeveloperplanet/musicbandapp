*** Settings ***
Documentation    STD.T08 - Devices, browsers and installation
...
...              Verify that the application can be installed on a band-hosted server and used on
...              the supported devices and browsers.
...
...              Test design technique: Use Case Test (checklist).
...              Requirements: SRS.EN_001, SRS.EN_002, SRS.QF_001.
Metadata         STD    STD.T08

Resource         ../resources/common.resource

Test Tags        STD.T08


*** Test Cases ***
STD.T08-TC01 Install on a band-hosted server
    [Tags]    STD.T08-TC01
    Manual Test    Needs a separate server hosted by the band.

STD.T08-TC02 Use on device D1-D4
    [Tags]    STD.T08-TC02
    Manual Test    Needs physical devices (desktop, iPhone with Safari, Android tablet with Chrome).
