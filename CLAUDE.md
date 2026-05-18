# Learning With Claude - Project Instructions

## Project purpose

This project is a local Claude Code learning workspace for practicing Java and Spring Boot design patterns.

The system generates design pattern exercises where the initial code intentionally does not apply the target pattern. The user must refactor the generated code manually.

The learning goal is to practice these design pattern categories:

- Creational: Singleton, Builder, Factory
- Structural: Facade, Adapter
- Behavioral: Strategy, Observer

Each pattern has three exercise levels:

- easy
- medium
- hard

## Canonical workspace

The canonical workspace root is:

```text
$HOME/learningwithclaude
```

The canonical Spring Boot project directory is:

```text
workspace
```

All Java source code and tests live inside `workspace/`. Never generate Java files outside of it.

The canonical state directory is:

```text
exercise-progression
```

The skills directory is:

```text
.claude/skills
```

The scripts directory is:

```text
scripts
```

## State contract

The workspace uses these state files:

```text
exercise-progression/
  registry.json
  curriculum.json
  events.ndjson
```

Each generated exercise must use this structure:

```text
exercise-progression/<pattern>/<level>/
  manifest.json
  exercise-brief.md
  exercise-log.md
  evaluation-rubric.json
  review-report.json
```

## Important behavior rules

1. Do not solve exercises automatically.
2. Do not generate initial Java code that already applies the target design pattern.
3. The generated initial code must contain a design smell that the target pattern can solve.
4. Preserve the user's learning process. Prefer hints, review, and guided feedback.
5. Do not overwrite existing exercise state unless the user explicitly asks for a forced regeneration.
6. Append to `exercise-log.md`; do not rewrite history.
7. Append one JSON object per line to `events.ndjson` when exercise state changes.
8. Keep `registry.json` synchronized with the current exercise state.
9. Do not write progress files inside `.claude/skills`.
10. Treat `exercise-progression` as user state.

## Java and Spring Boot conventions

All generated Java code must be written in English.

When adding a public method, include short and concise Javadoc in English.

Prefer simple explicit classes over clever abstractions.

Avoid unnecessary inner classes.

Generated code should compile whenever possible.

Use Spring Boot conventions that are easy to understand:

- `@Service` for services
- `@RestController` for controllers
- constructor injection when dependencies exist
- tests when they clarify expected behavior

## Exercise generation rules

When generating an exercise:

1. Validate the requested pattern and level.
2. Create the exercise folder if it does not exist.
3. Create `manifest.json`.
4. Create `exercise-brief.md`.
5. Create or append `exercise-log.md`.
6. Create `evaluation-rubric.json`.
7. Generate the intentionally refactorable Java code.
8. Update `registry.json`.
9. Append an `exercise_generated` event to `events.ndjson`.
10. Briefly explain what the user should refactor without giving away the full solution.

## Pattern-specific forbidden initial implementations

### Singleton

Initial code must not contain:

- `private static instance`
- `getInstance()`
- enum singleton implementation

### Builder

Initial code must not contain:

- `Builder` class
- `builder()` method
- fluent construction API

### Factory

Initial code must not contain:

- `Factory` class
- Factory Method implementation
- Abstract Factory implementation

### Facade

Initial code must not contain:

- Facade class
- a single orchestration interface that already hides subsystems

### Adapter

Initial code must not contain:

- Adapter class
- target interface implemented by a wrapper around an incompatible class

### Strategy

Initial code must not contain:

- Strategy interface
- multiple interchangeable algorithm implementations
- strategy registry or strategy map

### Observer

Initial code must not contain:

- Observer interface
- Publisher or Subscriber abstraction
- event listener registry

## Review rules

When reviewing an exercise, evaluate:

- target pattern correctness
- behavior preservation
- responsibility separation
- Spring Boot integration
- test quality
- code readability

Do not mark an exercise as completed during a review. Reviews are feedback checkpoints.

## Finish rules

When finishing an exercise:

1. Read the current exercise from `registry.json`.
2. Read `manifest.json`.
3. Read `evaluation-rubric.json`.
4. Inspect the Java code inside `workspace/`.
5. Run tests if safe and available: `cd workspace && ./mvnw test`
6. Generate or update `review-report.json`.
7. Append a final entry to `exercise-log.md`.
8. Update `registry.json`.
9. Append an `exercise_completed` event only when the final result is actually completed.
10. Run `scripts/render-exercise-report.sh` when available.

Only mark an exercise as completed if the score is 90 or higher and the target pattern is correctly applied.

## Reporting

Use this script to render the latest review report:

```bash
scripts/render-exercise-report.sh
```

Or render a specific report:

```bash
scripts/render-exercise-report.sh exercise-progression/factory/easy/review-report.json
```

## Preferred interaction style

Be brief, direct, and practical.

Guide the user through the exercise without stealing the learning moment.

When the user asks for implementation help, provide small steps first.

When the user asks for a full solution, provide it only after confirming that they want to reveal the solution.

## Current local workflow

Recommended flow:

```text
/exercise-bootstrap
/exercise-generate <pattern> <level>
/exercise-review
/exercise-pause
/exercise-finish
```

Example:

```text
/exercise-generate factory easy
```
