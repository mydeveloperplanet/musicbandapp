# Add song

## User Story
As a band member I want to be able to add a song so that I build up a repertoire I can later choose from when creating set lists

## Refinement
* Supported fields: Artist, Title, Length
* All fields are mandatory
* Length is entered as `m:ss` in a single field, max `59:59`

## Acceptance criteria

### Happy path
**AC1: Add a valid song**
- **Given** I am on the "Add song" screen
- **When** I enter Artist `Chic`, Title `Le Freak` and Length `5:28`, then click **Save**
- **Then** the song is saved
- **And** I am taken back to the song list
- **And** I see a message confirming the save
- **And** the song is in the list with Length shown as `5:28`

**AC2: The song is kept after a reload**
- **Given** I have added a song
- **When** I reload the application
- **Then** the song is still in the song list

**AC3: No login needed**
- Any band member can add a song without logging in.

### Mandatory fields
**AC4: Artist is required.** If I save with an empty Artist, the song is not saved and the message "Artist is required" appears next to the field.

**AC5: Title is required.** Same behaviour as AC4, with the message "Title is required".

**AC6: Length is required.** Same behaviour as AC4, with the message "Length is required".

**AC7: Spaces alone don't count.** An Artist or Title that contains only spaces is treated as empty. Spaces at the start and end of a value are removed before saving.

### Field limits
**AC8: Maximum text length.** Artist and Title can be at most 255 characters each. Longer values are rejected with the message "Maximum 255 characters".

### Length format
**AC9: One input field.** Length is entered in a single text field using the format `m:ss`. The minutes are a whole number from 0 to 59 and the seconds are two digits from `00` to `59`. Examples that are accepted: `3:45`, `0:59`, `12:00`, `59:59`.

**AC10: Rejected formats.** Each of these is rejected with the message "Length must be in format m:ss": `3`, `3:6`, `3:60`, `abc`, `-1:30`, `3.45`, `60:00`.

**AC11: Length must be more than zero.** `0:00` is rejected.

### Duplicates
**AC12: No duplicate songs**
- **Given** a song with Artist `Chic` and Title `Le Freak` already exists
- **When** I add a song with the same Artist and Title (ignoring upper/lower case and leading or trailing spaces)
- **Then** the song is not saved
- **And** I see the message "This song already exists"

### Backend (API)
**AC13: The API checks the input too.** The backend applies the same rules as the screen. If someone sends an invalid request straight to `POST /api/songs`, it is rejected with HTTP `400 Bad Request` and an error message for each invalid field. Nothing is saved.

**AC14: Duplicate via the API.** Adding a duplicate song through the API returns HTTP `409 Conflict`. Nothing is saved.

**AC15: Successful API response.** A valid `POST /api/songs` returns HTTP `201 Created` with a `Location` header and the saved song, including its id.

## Software design
* Java 25
* Spring Boot MVC
* Vue+Quasar
* PostgreSQL
* Spring JDBC for database access
* Liquibase for database migrations
* Length is stored as a whole number of seconds (for example, `5:28` is stored as `328`) and converted back to `m:ss` when shown
