---
name: exercise-bootstrap
description: Prepare the local Spring Boot design pattern exercise workspace. Use when the user wants to initialize or validate the learning workspace, registry, curriculum, and progression folders.
---

# Exercise Bootstrap Skill

## Purpose

Prepare the design pattern exercise workspace in the current project.

The canonical workspace root is:

```text
$HOME/learningwithclaude
```

The canonical state directory is:

```text
exercise-progression
```

## Responsibilities

When invoked, this skill must:

- Ensure the workspace root exists.
- Ensure `exercise-progression/` exists.
- Ensure `registry.json` exists.
- Ensure `curriculum.json` exists.
- Ensure `events.ndjson` exists.
- Validate that the current directory is intended to be the learning workspace.
- Detect whether the current directory also contains a Spring Boot project.
- Report missing pieces clearly.
- Avoid overwriting existing state unless the user explicitly asks for regeneration.

## Expected directories

```text
.claude/
  skills/

exercise-progression/
  registry.json
  curriculum.json
  events.ndjson
  templates/
```

## Spring Boot project detection

Java source code lives in a dedicated subdirectory called `workspace/`. A valid Spring Boot project should contain:

```text
workspace/pom.xml
workspace/src/main/java
workspace/src/test/java
```

If these are missing, explain that workspace state can still be initialized, but Java exercises cannot be generated until the Spring Boot project exists inside `workspace/`.

If the user needs to create the project, recommend running `scripts/springnew` and entering `workspace` as the project name.

## State rules

- Never delete `exercise-progression`.
- Never overwrite `registry.json` if it already exists.
- Never overwrite `curriculum.json` if it already exists.
- If `events.ndjson` does not exist, create it as an empty file.
- If initialization succeeds, append a `workspace_bootstrapped` event to `events.ndjson`.

## Event format

Append events as one JSON object per line:

```json
{"timestamp":"<ISO-8601 timestamp>","eventType":"workspace_bootstrapped","workspaceRoot":"<absolute path>"}
```

## Response format

After executing the bootstrap, respond with:

```
Workspace bootstrap completed.

Status:
- Registry: found|created
- Curriculum: found|created
- Events log: found|created
- Spring Boot project: detected|missing

Next step:
- Use /exercise-generate <pattern> <level>
```

## Constraints

- Keep the response brief.
- Do not generate exercise code.
- Do not modify Java files.
- Do not create a new Spring Boot app unless the user explicitly asks for it.
- You may suggest running `scripts/validate-exercise-state.sh` to verify workspace consistency.
