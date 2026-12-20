# View songs

## User Story
As a band member I want to see a list of songs because I want to see which songs have been added before

## Refinement
* Shown fields: Artist, Title, Length
* Length is shown as `m:ss`
* The list is sorted by Artist, then by Title (ignoring upper/lower case)
* The song list is the start screen of the application
* No login needed

## Acceptance criteria

### Happy path
**AC1: Show all songs**
- **Given** songs have been added
- **When** I open the application
- **Then** I see the song list with all songs
- **And** each row shows Artist, Title and Length

**AC2: Length is shown as m:ss**
- **Given** a song with a Length of 5 minutes and 28 seconds
- **When** I view the song list
- **Then** its Length is shown as `5:28`
- **And** a Length of 4 minutes and 5 seconds is shown as `4:05`

**AC3: Sort order**
- **Given** the songs `The Trammps – Disco Inferno`, `Stevie Wonder – Signed, Sealed, Delivered`, `chic – Le Freak`
- **When** I view the song list
- **Then** they are shown in this order: `chic – Le Freak`, `Stevie Wonder – Signed, Sealed, Delivered`, `The Trammps – Disco Inferno`

**AC4: No login needed**
- Any band member can see the song list without logging in.

### Empty list
**AC5: No songs yet**
- **Given** no songs have been added
- **When** I view the song list
- **Then** I see the message "No songs added yet"

### Navigation
**AC6: Go to Add song**
- **Given** I am on the song list
- **When** I click **Add song**
- **Then** I am taken to the "Add song" screen

### Error handling
**AC7: Songs cannot be loaded**
- **Given** the backend cannot be reached or returns an error
- **When** I view the song list
- **Then** I see the message "Songs could not be loaded"

### Backend (API)
**AC8: Get all songs.** `GET /api/songs` returns HTTP `200 OK` with a list of all songs, each including id, artist, title and length, in the sort order from AC3.

**AC9: Empty result.** When no songs exist, `GET /api/songs` returns HTTP `200 OK` with an empty list.

## Software design
* Java 25
* Spring Boot MVC
* Vue+Quasar
* PostgreSQL
* Spring JDBC for database access
* Liquibase for database migrations
* Length is stored as a whole number of seconds and converted to `m:ss` when shown
