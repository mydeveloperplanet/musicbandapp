# Manual test cases

Tests and cases of the STD that are not automated. They appear in the report as skipped with the
tag `manual`, and are executed by hand.

| STD ID | Title | Reason |
|---|---|---|
| STD.T06-TC13 | Persistence after restart | Restarts the Docker Compose landscape (`docker compose down` / `up -d`). |
| STD.T07-TC01 | Load with backend unavailable | Stops and starts the backend service of the Docker Compose landscape. |
| STD.T07-TC02 | Load with database unavailable | Stops and starts the database service of the Docker Compose landscape. |
| STD.T07-TC03 | Store with backend unavailable | Stops and starts the backend service of the Docker Compose landscape. |
| STD.T07-TC04 | Store with database unavailable | Stops and starts the database service of the Docker Compose landscape. |
| STD.T08-TC01 | Install on a band-hosted server | Needs a separate server hosted by the band. |
| STD.T08-TC02 | Use on device D1–D4 | Needs physical devices (desktop, iPhone with Safari, Android tablet with Chrome). |
| STD.T09 | Inspection checklist | Inspection of code, configuration and documentation by a reviewer. |
