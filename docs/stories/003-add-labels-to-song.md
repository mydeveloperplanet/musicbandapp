# Add labels to a song

## User Story
As a band member I want to be able to add labels to a song because songs have different characteristics

## Refinement
* A label is a short free-text value, for example `funk`, `disco`, `opener`, `encore`
* A song can have zero or more labels
* Labels are shared between songs: a label typed once can be picked again for other songs
* Labels can be added and removed on an existing song
* Labels are shown in the song list
* No login needed

## Acceptance criteria

### Add labels
**AC1: Add a new label to a song**
- **Given** the song `Chic – Le Freak` exists
- **When** I open the labels of this song, type `funk` and confirm
- **Then** the label `funk` is saved for this song
- **And** I see `funk` as a label on the song in the song list

**AC2: Pick an existing label**
- **Given** the label `disco` is already used on another song
- **When** I start typing `di` while adding a label
- **Then** `disco` is suggested
- **And** when I pick it, `disco` is added to the song

**AC3: Multiple labels**
- **Given** the song `Chic – Le Freak` has the label `funk`
- **When** I add the label `disco`
- **Then** the song has both labels `funk` and `disco`

**AC4: Labels in the song list**
- **Given** songs with labels exist
- **When** I view the song list
- **Then** the labels of each song are shown next to it, sorted alphabetically

### Remove labels
**AC5: Remove a label from a song**
- **Given** the song `Chic – Le Freak` has the labels `funk` and `disco`
- **When** I remove the label `disco`
- **Then** the song only has the label `funk`
- **And** other songs with the label `disco` keep it

### Validation
**AC6: Empty labels are not allowed.** A label that is empty or contains only spaces is not added. Spaces at the start and end of a label are removed before saving.

**AC7: Maximum label length.** A label can be at most 30 characters. Longer values are rejected with the message "Maximum 30 characters".

**AC8: No duplicate labels on a song.** Adding a label the song already has (ignoring upper/lower case) does nothing; the label is shown only once.

**AC9: One label, one spelling.** When a label is typed that already exists with different upper/lower case (for example `Disco` while `disco` exists), the existing label `disco` is used.

### Backend (API)
**AC10: Labels in the song data.** `GET /api/songs` returns the labels of each song as a list of label names.

**AC11: Set the labels of a song.** `PUT /api/songs/{id}/labels` with a list of label names replaces the labels of the song and returns HTTP `200 OK` with the updated song. Unknown labels are created.

**AC12: Get all labels.** `GET /api/labels` returns HTTP `200 OK` with all existing label names, sorted alphabetically, for use as suggestions.

**AC13: Validation in the API.** Invalid label names (see AC6 and AC7) are rejected with HTTP `400 Bad Request` and nothing is changed. An unknown song id returns HTTP `404 Not Found`.

## Software design
* Java 25
* Spring Boot MVC
* Vue+Quasar
* PostgreSQL
* Spring JDBC for database access
* Liquibase for database migrations
* Labels are stored in a separate `label` table with a case-insensitive unique name, linked to songs via a `song_label` table
