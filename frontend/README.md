# musicbandapp (frontend)

## Install the dependencies

```bash
pnpm install
# or: yarn/npm/bun install
```

## Generate the API client

`src/generated/` is not in git. Generate it from `api/openapi.yaml` before running `yarn dev` or `yarn typecheck` (from the repository root):

```bash
./mvnw -pl frontend generate-sources
```

### Start the app in development mode (HMR, error reporting, etc.)

```bash
quasar dev
```

### Format & Lint the files

```bash
pnpm run lint
# or: yarn/npm/bun run lint
```

...or just check formatting & linting:

```bash
pnpm run lint:check
# or: yarn/npm/bun run lint:check
```

### Build the app for production

```bash
quasar build
```

### Customize the configuration

See [Configuring quasar.config.js](https://v2.quasar.dev/quasar-cli-vite/quasar-config-file).
