# mas-core

## What it is

Shared library for all MAS microservices.

## Tech stack

- Java 25
- Gradle
- Spring Boot 4.1.1 (via `mas-bom`)

## Project structure

```
mas-bom/                                      # BOM of microservices
mas-core-domain/                              # core of microservices domain
mas-core-application/                         # core of microservices application
mas-core-infrastructure/                      # core of microservices infrastructure
```

## Code style

- Dependencies point inwards: `infrastructure` → `application` → `domain`; `infrastructure` exposes `domain` with `api`.
- Keep `domain` and `application` pure Java: no Spring, no Lombok, no contract DTOs.
- Put business errors in `MasBusinessError` (domain) and technical errors in `MasTechnicalError` (infrastructure).
- Exceptions are unchecked, extend `MasException`, start with `Mas` and end with `Exception`.
- Put business exceptions in `domain/exception`, technical ones in `infrastructure/web/rest/error`.
- Business exceptions extend abstract `MasBusinessException` (`domain/exception`).
- Technical exceptions extend abstract `MasTechnicalException` (`infrastructure/exception`).
- Subclasses of `MasBusinessException` and `MasTechnicalException` are `final`.
- A new case gets a new error code and its own exception.
- Error enum constants end with `_ERROR`.
- Do not write comments in code, except `// TODO:`.
- Do not concatenate strings with `+`.
- Do not hard-code values that a contract or configuration provides.
- Do not duplicate code.
- Prefer the simplest solution that works.
- Never remove requirements or dependencies without asking.

## Key commands

```bash
./gradlew build
./gradlew publishToMavenLocal
```

## Workflow

Stop only where a step says so; otherwise continue automatically.

1. Implement the change.
2. Ensure `./gradlew build publishToMavenLocal` passes.
3. Propose a commit message; after approval, commit.
4. Add every repeating pattern to this file.

## Git

- Commit messages follow `[<ticket>] <short description>`.
- Never commit without an approved commit message.
- Never push.

## Do not touch
