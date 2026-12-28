# mas-core

Shared library for all MAS microservices.

## Code style

- Dependencies point inwards: `infrastructure` → `application` → `domain`.
- Keep `domain` and `application` pure Java: no Spring, no Lombok, no contract DTOs.
- Follow the existing error and exception structure; a new case gets a new error code and its own exception.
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
4. Add a repeating pattern to this file only if the code does not already show it.

## Git

- Commit messages follow `[<ticket>] <short description>`.
- Never commit without an approved commit message.
- Never push.
