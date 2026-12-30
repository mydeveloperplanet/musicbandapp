# Music Band App

## Docker

### Prerequisites

- Docker with buildx (`docker buildx ls`)
- Java 25 (or use the bundled Maven wrapper `./mvnw`)

### Build the modules

```bash
./mvnw clean install
```

Rerun this after every change to the backend or frontend; the image is built from these artifacts.

### Build the image

```bash
./mvnw -pl docker package docker:build
```

This creates the image `musicbandapp:0.0.1-SNAPSHOT`.

### Run

```bash
docker compose -f docker/compose.yaml up -d
```

Open http://localhost:8088.

### Stop

```bash
docker compose -f docker/compose.yaml down
```

Add `-v` to also remove the database volume.
