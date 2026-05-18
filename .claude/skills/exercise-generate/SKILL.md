---
name: exercise-generate
description: Generate a Spring Boot design pattern exercise with intentionally refactorable code. Use with arguments like /exercise-generate factory medium.
---

# Exercise Generate Skill

## Purpose

Generate a new Spring Boot exercise for practicing a design pattern.

Invocation examples:

```
/exercise-generate singleton easy
/exercise-generate factory medium
/exercise-generate strategy hard
```

Arguments:

```
$ARGUMENTS
```

Expected argument format: `<pattern> <level>`

## Supported patterns

- singleton
- builder
- factory
- facade
- adapter
- strategy
- observer

## Supported levels

- easy
- medium
- hard

## Core rule

**The generated Java code must NOT already implement the target design pattern.**

The generated code must contain a design problem that the user can refactor using the target pattern.

This is the most important rule. Never violate it.

## Responsibilities

When invoked, this skill must:

1. Parse the requested pattern and level from `$ARGUMENTS`.
2. Validate the pattern against `exercise-progression/curriculum.json`.
3. Validate the level against `exercise-progression/curriculum.json`.
4. Create the exercise directory: `exercise-progression/<pattern>/<level>`
5. Create these files if they do not exist:
   - `manifest.json`
   - `exercise-brief.md`
   - `exercise-log.md`
   - `evaluation-rubric.json`
6. Generate intentionally imperfect Spring Boot code inside `workspace/src/main/java`.
7. Add tests inside `workspace/src/test/java` only if they help define expected behavior without solving the pattern.
8. Update `registry.json`.
9. Append an `exercise_generated` event to `events.ndjson`.

## Exercise ID format

```
<pattern>-<level>-001
```

Example: `factory-medium-001`

## Generated code rules

The code must:

- Be written in English.
- Be simple enough to understand.
- Be realistic enough to justify the pattern.
- Compile whenever possible.
- Preserve a clear refactoring path.
- **Avoid using the target pattern in the initial implementation.**
- Include short and concise Javadoc on public methods.
- Avoid unnecessary inner classes.
- Prefer explicit classes over clever abstractions.

## Forbidden initial implementations

### Singleton

Do not generate:

- `private static instance`
- `getInstance()`
- enum singleton

### Builder

Do not generate:

- `Builder` class
- `builder()` method
- fluent construction API

### Factory

Do not generate:

- `Factory` class
- Factory Method
- Abstract Factory

### Facade

Do not generate:

- `Facade` class
- single orchestration interface hiding subsystems

### Adapter

Do not generate:

- `Adapter` class
- implements target interface while wrapping incompatible class

### Strategy

Do not generate:

- `Strategy` interface
- multiple interchangeable algorithm implementations
- strategy map

### Observer

Do not generate:

- `Observer` interface
- Publisher/Subscriber abstraction
- event listener registry

## Pattern exercise ideas

### Singleton

Create code where multiple services instantiate the same configuration or cache object manually.

### Builder

Create code where a complex DTO/entity is constructed with long constructors or repeated setters.

### Factory

Create code where a service uses conditionals to create or choose concrete behaviors.

### Facade

Create code where a controller coordinates too many services directly.

### Adapter

Create code where an external or legacy response has to be manually translated in multiple places.

### Strategy

Create code where a service contains multiple conditional algorithms.

### Observer

Create code where several side effects are called directly after a business action.

## Difficulty rules

### Easy

- 2 to 4 classes.
- Very obvious smell.
- Minimal Spring usage.
- Simple tests.

### Medium

- 4 to 7 classes.
- More realistic service/controller structure.
- Some duplication or coupling.
- Tests cover main behavior.

### Hard

- 7+ classes.
- More business rules.
- Several refactoring decisions.
- Tests should catch behavior regressions.

## Manifest requirements

Create: `exercise-progression/<pattern>/<level>/manifest.json`

Use this structure:

```json
{
  "contractVersion": "1.0.0",
  "id": "<pattern>-<level>-001",
  "pattern": "<pattern>",
  "patternName": "<Pattern Name>",
  "category": "<creational|structural|behavioral>",
  "level": "<easy|medium|hard>",
  "status": "generated",
  "title": "<short title>",
  "objective": "<brief objective>",
  "rules": {
    "initialCodeMustNotUseTargetPattern": true,
    "userMustRefactorCode": true,
    "agentMustNotSolveExerciseAutomatically": true,
    "agentCanProvideHints": true,
    "agentCanReviewCode": true,
    "agentCanGenerateTests": true
  },
  "springProject": {
    "expectedRoot": "$HOME/learningwithclaude/workspace",
    "sourceRoot": "workspace/src/main/java",
    "testRoot": "workspace/src/test/java"
  },
  "exerciseState": {
    "path": "exercise-progression/<pattern>/<level>",
    "briefPath": "exercise-progression/<pattern>/<level>/exercise-brief.md",
    "logPath": "exercise-progression/<pattern>/<level>/exercise-log.md",
    "rubricPath": "exercise-progression/<pattern>/<level>/evaluation-rubric.json",
    "reviewReportPath": "exercise-progression/<pattern>/<level>/review-report.json"
  },
  "generatedFiles": [],
  "modifiedFiles": [],
  "forbiddenInitialImplementations": [],
  "expectedRefactorSignals": [],
  "createdAt": "<ISO-8601 timestamp>",
  "updatedAt": "<ISO-8601 timestamp>"
}
```

## Exercise brief requirements

Create: `exercise-progression/<pattern>/<level>/exercise-brief.md`

Include these sections:

```
# <Pattern Name> - <Level>

## Goal

## Context

## What you should detect

## Expected direction

## Rules

## How to run
```

Do not include the final solution. Do not implement the target pattern in the brief.

## Exercise log requirements

Create or append to: `exercise-progression/<pattern>/<level>/exercise-log.md`

Initial entry format:

```
# Exercise Log

## <timestamp>

Status: generated

Summary:
- Initial exercise generated.
- The code intentionally does not apply the target pattern.
- The user must refactor the code.

Next step:
- Identify the design smell and propose the refactor.
```

## Evaluation rubric requirements

Create: `exercise-progression/<pattern>/<level>/evaluation-rubric.json`

```json
{
  "contractVersion": "1.0.0",
  "pattern": "<pattern>",
  "level": "<level>",
  "maxScore": 100,
  "criteria": [
    {
      "id": "pattern_applied",
      "name": "Target pattern applied correctly",
      "weight": 30
    },
    {
      "id": "behavior_preserved",
      "name": "Existing behavior preserved",
      "weight": 20
    },
    {
      "id": "responsibility_separation",
      "name": "Responsibilities are clearly separated",
      "weight": 20
    },
    {
      "id": "spring_integration",
      "name": "Spring Boot integration is clean",
      "weight": 10
    },
    {
      "id": "test_quality",
      "name": "Tests cover relevant behavior",
      "weight": 10
    },
    {
      "id": "code_readability",
      "name": "Code is readable and maintainable",
      "weight": 10
    }
  ]
}
```

The sum of all weights must equal 100.

## Registry update

After generating the exercise, update `exercise-progression/registry.json`:

```json
{
  "currentExercise": {
    "id": "<pattern>-<level>-001",
    "pattern": "<pattern>",
    "category": "<category>",
    "level": "<level>",
    "status": "generated",
    "path": "exercise-progression/<pattern>/<level>",
    "startedAt": "<timestamp>",
    "updatedAt": "<timestamp>"
  }
}
```

Increment `summary.generated`.

## Event update

Append to `exercise-progression/events.ndjson`:

```json
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_generated","exerciseId":"<id>","pattern":"<pattern>","level":"<level>"}
```

## Response format

After generation, respond with:

```
Exercise generated.

Pattern: <Pattern Name>
Level: <level>
Path: exercise-progression/<pattern>/<level>

Generated files:
- ...

Your task:
- Refactor the code to apply <Pattern Name> without changing the external behavior.
```

## Constraints

- Do not solve the exercise.
- Do not apply the target pattern in the generated initial code.
- Do not overwrite an existing exercise unless the user explicitly says `force`.
- Keep explanations short.
- Never reveal the full solution pattern in the brief or log.
