# 3.2.4 UC04 — Manage labels

| Field | Value |
|---|---|
| ID | UC04 |
| Name | Manage labels |
| Status | Active |
| Goal | The band member maintains the set of labels that can be used to characterize songs. |
| Primary actor | Band Member |
| Secondary actors | None |
| Trigger | The band member chooses to manage labels. |
| States/modes | all |
| Preconditions | None |
| Success postconditions | The labels are created, renamed or deleted as requested; renames apply to all songs using the label; only labels that no song uses are deleted. |
| Failed postconditions | The labels and the labels of all songs are unchanged. |

## Main success scenarios

### A – List labels

1. The band member chooses to manage labels.
2. The system shows all existing labels, sorted alphabetically.

### B – Create label

1. The band member chooses to manage labels.
2. The system shows all existing labels.
3. The band member chooses to create a label, enters its name and saves.
4. The system checks the name and verifies that no label with the same name, ignoring upper/lower case, exists.
5. The system stores the label and shows the list of labels including the new label.

### C – Rename label

1. The band member chooses to manage labels.
2. The system shows all existing labels.
3. The band member chooses to rename a label, enters the new name and saves.
4. The system checks the name and verifies that no other label with the same name, ignoring upper/lower case, exists.
5. The system stores the new name, which applies to all songs using the label, and shows the list of labels.

### D – Delete label

1. The band member chooses to manage labels.
2. The system shows all existing labels.
3. The band member chooses to delete a label.
4. The system asks the band member to confirm the deletion.
5. The band member confirms.
6. The system verifies that no song uses the label.
7. The system deletes the label and shows the list of labels.

## Alternative and error flows

### E – Invalid name

Also applies to C.4.

B.4.a.1. The system finds that the name is invalid.

B.4.a.2. The system shows what is invalid and stores nothing.

B.4.a.3. The band member corrects the name and continues with B.3.

### F – Name already exists

Also applies to C.4.

B.4.b.1. The system finds that a label with the same name, ignoring upper/lower case, already exists.

B.4.b.2. The system shows that the label already exists and stores nothing.

B.4.b.3. The band member changes the name and continues with B.3.

### G – Cancel

Also applies to C.3.

B.3.1. The band member cancels instead of saving.

B.3.2. The system stores nothing and shows the list of labels; the use case ends.

### H – Deletion not confirmed

D.5.1. The band member does not confirm the deletion.

D.5.2. The system leaves the label unchanged and shows the list of labels; the use case ends.

### I – Label in use

D.6.1. The system finds that one or more songs use the label.

D.6.2. The system shows that the label is in use, leaves it unchanged and shows the list of labels; the use case fails.

## Requirements

#### SRS.UC04_001 - List labels

The system shall show all existing labels in alphabetical order.

<u>Rationale:</u> Band members need an overview of the labels available for characterizing songs.

<u>Test method:</u> Test

#### SRS.UC04_002 - Create label

The system shall enable the band member to create a label.

<u>Rationale:</u> New labels are needed to characterize songs in new ways.

<u>Test method:</u> Test

#### SRS.UC04_003 - Unique label names

The system shall treat label names that differ only in upper/lower case as the same label and reject creating or renaming a label to a name that another label already has, showing that the label already exists and storing nothing.

<u>Rationale:</u> Each label must have one spelling, so songs are characterized consistently.

<u>Test method:</u> Test

#### SRS.UC04_004 - Reject invalid label name

When a label name is invalid, the system shall show what is invalid and store nothing.

<u>Rationale:</u> Only meaningful label names may be stored.

<u>Test method:</u> Test

#### SRS.UC04_005 - Rename label

The system shall enable the band member to rename a label, with the new name applying to all songs that use the label.

<u>Rationale:</u> Correcting a label name must not require editing every song.

<u>Test method:</u> Test

#### SRS.UC04_006 - Delete unused label

The system shall enable the band member to delete a label that no song uses, after the band member has confirmed the deletion.

<u>Rationale:</u> Obsolete labels must be removable; confirmation prevents accidental deletion.

<u>Test method:</u> Test

#### SRS.UC04_007 - Refuse deleting a label in use

The system shall refuse to delete a label that is used by one or more songs, show that the label is in use and leave the label unchanged.

<u>Rationale:</u> Deleting a label must not silently change the characterization of songs.

<u>Test method:</u> Test

#### SRS.UC04_008 - Cancel label changes

When the band member cancels creating or renaming a label, or does not confirm a deletion, the system shall leave the labels unchanged and show the list of labels.

<u>Rationale:</u> The band member must be able to abandon changes without side effects.

<u>Test method:</u> Test
