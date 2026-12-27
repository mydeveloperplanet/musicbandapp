# OpenAPI rules (Zalando RESTful API Guidelines)

Source: https://opensource.zalando.com/restful-api-guidelines/ — consult it for anything not covered here. Numbers refer to Zalando rule IDs.

## General

- API first: the spec is the contract; write it before code (#100).
- OpenAPI 3.x, single file `api/openapi.yaml`, written in YAML (#101).
- English, consistent terminology from the SRS glossary.

## Meta information

- `info.title`, `info.description`, `info.version` (semantic versioning, #116), `info.contact` (#218).
- `info.x-api-id` — a UUID, never changed (#215).
- `info.x-audience` — e.g. `component-internal` or `external-public` (#219).

## Security

- Define `components.securitySchemes` and apply `security` to operations (#104). Use bearer/OAuth2 when authentication exists; document explicitly when an endpoint is public.
- Define scopes/permissions per operation where authorization applies (#105).

## Compatibility and versioning

- Do not break backward compatibility (#106); prefer adding optional fields.
- No version in the URL (#115). If versioning is unavoidable, use media type versioning (#114).
- Treat open-ended enums with `x-extensible-enum` when values may grow (#112).

## Paths and naming

- Plural resource names (#134), kebab-case path segments (#129), e.g. `/music-bands/{band_id}/members`.
- Path and query parameters in snake_case (#130).
- No trailing slashes (#136); no verbs in paths (#138); max ~3 nesting levels (#147).
- Identify resources with stable IDs; prefer UUIDs, exposed as `string` with `format: uuid`.

## JSON payloads

- Property names snake_case (#118), consistent across the API.
- Arrays have pluralized names (#120).
- Enum values UPPER_SNAKE_CASE strings (#240).
- Dates/times: `format: date` / `format: date-time` (RFC 3339) (#169); durations ISO 8601 (#127).
- Money: object with `amount` (string/decimal) and `currency` (ISO 4217) (#173).
- Do not use `null` for empty arrays; return `[]` (#124). Boolean properties must not be null (#122).
- Top-level response is always an object, never an array (#110).
- Define every field's constraints: `required`, `maxLength`, `minLength`, `pattern`, `minimum`, `maximum`, `maxItems`, `format`. `additionalProperties: false` on request bodies.

## HTTP methods (#148, #149)

| Method | Use | Typical success |
|---|---|---|
| GET | read resource / collection, no body | 200 |
| POST | create (server assigns ID) | 201 + `Location` header |
| PUT | full replace (idempotent) | 200 or 204 |
| PATCH | partial update (`application/merge-patch+json` preferred) | 200 or 204 |
| DELETE | delete (idempotent) | 204 |

## Status codes (#150, #151, #243)

- Use only official codes, document all relevant ones per operation.
- Common: 200, 201, 204, 400, 401, 403, 404, 409, 412, 415, 422 (if used consistently), 429, 500, 503.
- Errors use **Problem JSON** (RFC 9457), media type `application/problem+json` (#176). Reference the `ProblemDetail` schema (mapped to `org.springframework.http.ProblemDetail` in the generator config).
- Do not expose stack traces or internal details (#177).

## Headers

- Kebab-case header names (#132); standard headers only where possible (#133).
- `Location` for 201 (#180). Support `ETag` / `If-Match` for optimistic locking where concurrent updates matter (#182).

## Collections and pagination

- Support pagination for collections that can grow (#159); prefer cursor-based (#160).
- Response object: `{ "items": [...], "self": ..., "next": ..., "prev": ... }` or cursors (#161, #248).
- Query parameters: `limit`, `cursor`, `sort` (`+field`/`-field`), filters in snake_case (#137).
- Define a maximum `limit`.

## Operation documentation

- Each operation: `operationId` (camelCase, used for generated method names), `summary`, `description` with SRS IDs, `tags` (one per resource → one generated interface since `useTags=true`).
- Reusable components for parameters, schemas and responses.
