# 4.2 Concept of execution

Every user action in SIC_001 that needs data results in a REST request to SIC_002, which validates it, reads or changes data in SIC_003 within one transaction and returns the result or an error response; SIC_001 then shows the result. Failures to reach SIC_002 or SIC_003 are handled as described in SDD.DD_006 and are not repeated in each diagram. Cancelling stores nothing and is handled by SIC_001 alone.

The sequence diagrams use the actors of the SRS and the software units of [4.1](../4.1-software-item-components.md) as participants. Each use case has its own subclause; each diagram is a subclause of it and may cover several SRS flows.
