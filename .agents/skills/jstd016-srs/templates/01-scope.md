# 1 Scope

## 1.1 Identification

<Identification number(s), title(s), abbreviation(s), version and release of the system and software to which this SRS applies.>

## 1.2 System overview

<Purpose of the system and software; general nature; history of development, operation and maintenance; project sponsor, acquirer, user, developer and maintenance organizations; current and planned operating sites; other relevant documents.>

### System context

The context diagram shows the system and its actors only. Source: [diagrams/context-diagram.puml](diagrams/context-diagram.puml).

<!-- Only the system and actors. No databases, servers or frameworks. Keep identical to diagrams/context-diagram.puml. -->

```plantuml
@startuml context-diagram
!include <C4/C4_Context>

title System Context diagram – <System name>

Person(<actorId>, "<Actor name>", "<Actor description>")

System(<systemId>, "<System name>", "<System description>")

Rel(<actorId>, <systemId>, "<Uses for …>", "<Channel, e.g. Web browser>")

SHOW_LEGEND()
@enduml
```

| Actor | Description |
|---|---|
| <Actor name> | <description> |

## 1.3 Document overview

This document specifies the requirements for <software item> in accordance with J-STD-016-1995, Annex F.2.4. It is split into one file per clause and one file per use case (see [README](README.md)).

<Security or privacy protection considerations associated with the use of this document.>
