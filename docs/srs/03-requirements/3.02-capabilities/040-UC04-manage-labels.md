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
| Success postconditions | The labels are created, renamed or deleted as requested; renames and deletions apply to all songs using the label. |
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
6. The system deletes the label, removes it from all songs and shows the list of labels.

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
