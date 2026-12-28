# 3.2 Software item capability requirements

Each capability is specified as a use case in a separate file (3.2.1, 3.2.2, …). Files are ordered by their sort prefix; the UC number is a permanent identifier and does not indicate position. The unnumbered sections below give an overview of all capabilities.

### Use Case Model

![Use case model](../../diagrams/use-case-model.svg)

Source: [diagrams/use-case-model.puml](../../diagrams/use-case-model.puml)

### Actors

| Actor | Description | Interface |
|---|---|---|
| Band Member | Member of the band that uses the system. All band members have the same rights. | [IF-01](../3.03-external-interfaces.md#332-if-01--band-member-user-interface) |

### Services

- **[UC02 View repertoire](010-UC02-view-repertoire.md)** (3.2.1) – The band member sees all songs in the repertoire with their labels.
- **[UC01 Add song](020-UC01-add-song.md)** (3.2.2) – The band member adds a song, optionally with existing labels, to the repertoire.
- **[UC03 Edit song](030-UC03-edit-song.md)** (3.2.3) – The band member changes the details of a song and selects or deselects its labels.
- **[UC04 Manage labels](040-UC04-manage-labels.md)** (3.2.4) – The band member lists, creates, renames and deletes unused labels.
