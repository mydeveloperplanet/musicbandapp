# Interface and data checklist (F.2.4 3.3.x a–g)

Use for external interfaces (3.3), internal interfaces (3.4), internal data (3.5) and use case
inputs/outputs (3.2). Include only what applies; note differences in expectations between the
interfacing entities.

a) Priority the software item assigns the interface
b) Type of interface (real-time data transfer, storage-and-retrieval, REST/messaging, UI, …)
c) Individual data elements:
   1. Names: project-unique ID, natural-language name, standard data element name, technical name (field/variable), abbreviations/synonyms
   2. Data type
   3. Size and format
   4. Units of measurement
   5. Range or enumeration of values
   6. Accuracy and precision
   7. Priority, timing, frequency, volume, sequencing, updatability, business rules
   8. Security and privacy constraints
   9. Sources and recipients
d) Data element assemblies (records, messages, files, displays, reports):
   1. Names (as above)
   2. Constituent data elements and structure (number, order, grouping)
   3. Medium and structure on the medium
   4. Visual and auditory characteristics (layout, colours, fonts, icons, sounds)
   5. Relationships among assemblies (sorting/access)
   6. Priority, timing, frequency, volume, sequencing, updatability, business rules
   7. Security and privacy constraints
   8. Sources and recipients
e) Communication methods: IDs, links/media, message formatting, flow control, transfer rate and periodicity, routing/addressing/naming, transmission services, security (encryption, authentication, auditing)
f) Protocols: IDs, priority/layer, packeting, legality checks/error control/recovery, synchronization (connect, maintain, terminate), status/reporting
g) Other characteristics (physical compatibility, etc.)

Suggested table for data elements:

| ID | Name | Technical name | Type | Size/format | Unit | Range | Precision | Constraints / rules | Source → Recipient |
|---|---|---|---|---|---|---|---|---|---|
