# OWASP ASVS Level 1 — backend checklist

Baseline: OWASP Application Security Verification Standard 5.0, Level 1 (https://github.com/OWASP/ASVS). Verify the exact requirement IDs against the current standard when reporting. Report each item as Met / N/A / Gap with evidence (class, config, test).

## V1 Encoding and sanitization

- [ ] All SQL via `JdbcClient` named parameters; no string concatenation/formatting of input into SQL, ORDER BY columns from an allow-list.
- [ ] JSON output by Jackson only (no hand-built JSON strings).
- [ ] No OS command execution, no dynamic expression evaluation (SpEL) on user input.

## V2 Validation and business logic

- [ ] Every input constrained in the OpenAPI spec (type, length, pattern, range, required) and enforced via generated `@Valid` bean validation.
- [ ] Request bodies reject unknown properties where the spec says `additionalProperties: false`.
- [ ] Business rules from the SRS enforced server-side in the service layer (never trust the client).

## V3 Web frontend security (API relevant parts)

- [ ] Responses declare a correct `Content-Type` (incl. charset where applicable).
- [ ] Security headers: `X-Content-Type-Options: nosniff`, appropriate `Cache-Control` for sensitive data.
- [ ] CORS: explicit allow-list of origins, no `*` with credentials.

## V4 API and web service

- [ ] HTTP methods restricted to those in the spec; others return 405.
- [ ] Content type of requests validated (415 for unsupported).

## V5 File handling (if applicable)

- [ ] Size limits, type validation, no user-controlled file paths.

## V6 / V7 / V8 Authentication, session, authorization (if the SRS requires users)

- [ ] Spring Security on all endpoints by default; public endpoints explicitly listed.
- [ ] Authorization checked server-side for every operation and every object (no IDOR: verify ownership in the service/query).
- [ ] Stateless JWT/OAuth2 resource server or secure session settings; no credentials in URLs.
- [ ] Passwords (if stored) hashed with a Spring Security `PasswordEncoder` (Argon2/bcrypt).

## V11 Cryptography

- [ ] No custom crypto; random IDs via `UUID.randomUUID()` / `SecureRandom`.

## V12 Secure communication

- [ ] TLS terminated in front of or by the application in non-local environments (document).

## V13 Configuration

- [ ] No secrets in source or `application.yaml`; use environment variables / external config.
- [ ] Actuator: only `health` (and `info`) exposed; details hidden.
- [ ] Dependencies current, no known critical vulnerabilities (mention if a scan is not configured).
- [ ] Error responses (`ProblemDetail`) do not leak stack traces, SQL, or internal class names (`server.error.include-stacktrace=never`).

## V14 Data protection

- [ ] Sensitive data not logged, not cached, not returned beyond what the spec defines.

## V16 Security logging and error handling

- [ ] Security-relevant events (auth failures, access denied, validation failures) logged without sensitive data.
- [ ] Log injection prevented (structured logging / no raw CRLF from input).
- [ ] Generic 500 handler returns a problem+json without internal details.
