# 6 Requirements traceability

## 6.1 Design elements → SRS requirements

| Design element | SRS requirements / use cases |
|---|---|
| SDD.DD_001 | SRS.EI_001, SRS.DC_001, SRS.DC_002, SRS.DC_003 |
| SDD.DD_002 | SRS.EN_001, SRS.QF_001 |
| SDD.DD_003 | SRS.EN_002 |
| SDD.DD_004 | SRS.ID_001, SRS.DC_004, SRS.DC_005, SRS.DC_006 |
| SDD.DD_005 | SRS.OR_001 |
| SDD.DD_006 | SRS.OR_002 |
| SDD.DD_007 | SRS.PR_001 |
| IF-02 (OpenAPI) | SRS.EI_001, SRS.SP_001, SRS.UC01_001–004, SRS.UC02_001–003, SRS.UC03_001–004, SRS.UC04_001–006 |
| SIC_001 | SRS.EI_001, SRS.EN_001, SRS.QF_001, SRS.OR_002, UC01, UC02, UC03, UC04 |
| SIC_002 | SRS.SP_001, SRS.EN_002, SRS.PR_001, SRS.OR_001, SRS.OR_002, UC01, UC02, UC03, UC04 |
| SIC_003 | SRS.ID_001, SRS.DC_004 |

## 6.2 SRS requirements → design elements

| SRS requirement / use case | Design elements |
|---|---|
| UC02 | SIC_001, SIC_002, [4.2.1](04-architectural-design/4.2-concept-of-execution/010-UC02-view-repertoire/010-view-repertoire.md) |
| SRS.UC02_001 | IF-02, SIC_001, SIC_002 |
| SRS.UC02_002 | IF-02, SIC_002 |
| SRS.UC02_003 | IF-02, SIC_002 |
| SRS.UC02_004 | SIC_001 |
| UC01 | SIC_001, SIC_002, [4.2.2](04-architectural-design/4.2-concept-of-execution/020-UC01-add-song/010-add-song.md) |
| SRS.UC01_001 | IF-02, SIC_001, SIC_002 |
| SRS.UC01_002 | IF-02, SIC_001, SIC_002 |
| SRS.UC01_003 | IF-02, SIC_001, SIC_002 |
| SRS.UC01_004 | IF-02, SIC_002, SIC_003 |
| SRS.UC01_005 | SIC_001 |
| SRS.UC01_006 | SIC_001 |
| UC03 | SIC_001, SIC_002, [4.2.3](04-architectural-design/4.2-concept-of-execution/030-UC03-edit-song/010-edit-song.md) |
| SRS.UC03_001 | IF-02, SIC_001, SIC_002 |
| SRS.UC03_002 | IF-02, SIC_001, SIC_002 |
| SRS.UC03_003 | IF-02, SIC_001, SIC_002 |
| SRS.UC03_004 | IF-02, SIC_002, SIC_003 |
| SRS.UC03_005 | SIC_001 |
| SRS.UC03_006 | SIC_001 |
| UC04 | SIC_001, SIC_002, [4.2.4](04-architectural-design/4.2-concept-of-execution/040-UC04-manage-labels/000-introduction.md) |
| SRS.UC04_001 | IF-02, SIC_001, SIC_002 |
| SRS.UC04_002 | IF-02, SIC_001, SIC_002 |
| SRS.UC04_003 | IF-02, SIC_002, SIC_003 |
| SRS.UC04_004 | IF-02, SIC_002 |
| SRS.UC04_005 | IF-02, SIC_001, SIC_002 |
| SRS.UC04_006 | IF-02, SIC_002, SIC_003 |
| SRS.UC04_007 | SIC_001 |
| SRS.EI_001 | SDD.DD_001, SIC_001 |
| SRS.ID_001 | SDD.DD_004, SIC_003 |
| SRS.SP_001 | IF-02, SIC_002 |
| SRS.EN_001 | SDD.DD_002, SIC_001 |
| SRS.EN_002 | SDD.DD_003, SIC_002 |
| SRS.QF_001 | SDD.DD_002, SIC_001 |
| SRS.DC_001 | SDD.DD_001 |
| SRS.DC_002 | SDD.DD_001 |
| SRS.DC_003 | SDD.DD_001 |
| SRS.DC_004 | SDD.DD_004, SIC_003 |
| SRS.DC_005 | SDD.DD_004 |
| SRS.DC_006 | SDD.DD_004 |
| SRS.PR_001 | SDD.DD_007, SIC_002 |
| SRS.OR_001 | SDD.DD_005, SIC_002 |
| SRS.OR_002 | SDD.DD_006, SIC_001, SIC_002 |
