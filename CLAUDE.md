# mas-core

Shared library for all MAS microservices.

## Code style

- Dependencies point inwards: `infrastructure` → `application` → `domain`.
- Keep `domain` and `application` pure Java: no Spring, no Lombok, no contract DTOs.
- A new error case gets a new error code and its own exception.
- No comments in code or build files, except `// TODO:`.
- Do not concatenate strings with `+`.
- Do not hard-code values that a contract or configuration provides.
- Prefer the simplest solution that works; do not duplicate code.

## Key commands

```bash
./gradlew build
./gradlew publishToMavenLocal
```

## Workflow

Stop only where a step says so; otherwise continue automatically.

1. Implement the change.
2. Ensure `./gradlew build publishToMavenLocal` passes.
3. Propose a commit message and stop; commit only after approval.
4. Add a repeating pattern to this file only if the code does not already show it.

## Git

- Commit messages follow `[<ticket>] <short description>`.
- Never push; after a commit, give the ready-to-run `git push` command.
