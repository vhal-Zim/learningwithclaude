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

---

## Pattern Introduction: <Pattern Name>

**What it is:** <one sentence definition>

**Problem it solves:** <the concrete pain point>

**Key structure:**
- <role 1>
- <role 2>
- <role 3 if applicable>

**When to use it:**
- <signal 1>
- <signal 2>
- <signal 3 if applicable>

**Reference:** <Refactoring Guru URL>

---

Your task:
- Refactor the code to apply <Pattern Name> without changing the external behavior.
```

## Pattern introduction

After generating the exercise files, always output a **Pattern Introduction** section
before the task description. This gives the user enough conceptual background to work
without needing to look it up themselves.

The introduction must include:

1. **What it is** — one sentence definition.
2. **Problem it solves** — the concrete pain point that motivates the pattern.
3. **Key structure** — the 2–4 building blocks (class roles), described in plain language.
4. **When to use it** — 2–3 concrete signals that indicate the pattern is needed.
5. **Reference** — a link to the Refactoring Guru page for that pattern.

Keep the total introduction under 20 lines. Do not reveal the solution or show
refactored code. The introduction is conceptual, not prescriptive.

### Refactoring Guru reference URLs

- Singleton:  https://refactoring.guru/design-patterns/singleton
- Builder:    https://refactoring.guru/design-patterns/builder
- Factory:    https://refactoring.guru/design-patterns/factory-method
- Facade:     https://refactoring.guru/design-patterns/facade
- Adapter:    https://refactoring.guru/design-patterns/adapter
- Strategy:   https://refactoring.guru/design-patterns/strategy
- Observer:   https://refactoring.guru/design-patterns/observer

### Per-pattern introduction content

**Singleton**
Ensures a class has only one instance and provides a global access point to it.
Solves the problem of multiple disconnected instances of a shared resource (config,
cache, connection pool) getting out of sync.
Key roles: the class itself holds the single instance and controls access via a
static method. The constructor is private to prevent external instantiation.
Use when: shared state must be consistent across the app; instantiation is expensive
and should happen once; a single coordination point is required.

**Builder**
Separates the construction of a complex object from its representation.
Solves long constructors or repeated setter chains that are error-prone and hard to read.
Key roles: Builder (assembles parts step by step), Director (optional, drives the
build), Product (the resulting object).
Use when: an object needs many optional parameters; construction order matters;
you want readable, self-documenting object creation.

**Factory**
Defines an interface for creating objects but lets subclasses or a method decide
which class to instantiate.
Solves direct `new ConcreteType()` calls scattered across logic that make the code
hard to extend.
Key roles: Creator (declares the factory method), ConcreteCreator (overrides it),
Product interface, ConcreteProduct implementations.
Use when: the exact type to create depends on runtime input; you want to decouple
creation from usage; adding a new type should not require changing existing code.

**Facade**
Provides a simplified interface to a complex subsystem.
Solves the problem of a client knowing too much about internal components and being
tightly coupled to all of them.
Key roles: Facade (single entry point), Subsystems (the underlying classes that do
the real work).
Use when: a controller or service directly orchestrates many collaborators; clients
need only a fraction of a subsystem's functionality.

**Adapter**
Converts the interface of a class into another interface that clients expect.
Solves incompatibility between an existing class and the interface a client requires,
without modifying either.
Key roles: Target interface (what the client expects), Adaptee (the incompatible
class), Adapter (wraps Adaptee and implements Target).
Use when: you use a third-party or legacy class whose interface does not match your
domain model; translation logic is repeated in multiple places.

**Strategy**
Defines a family of algorithms, encapsulates each one, and makes them interchangeable.
Solves large conditionals (if/switch) that select between algorithms inside a single class.
Key roles: Strategy interface (common contract), ConcreteStrategies (each algorithm),
Context (holds a reference to a Strategy and delegates work to it).
Use when: a class has multiple behaviors that vary by condition; algorithms should be
swappable at runtime; you want to add new behaviors without modifying the context.

**Observer**
Defines a one-to-many dependency so that when one object changes state, all its
dependents are notified automatically.
Solves direct calls to multiple side-effect methods after a business event, which
creates tight coupling between the publisher and its consumers.
Key roles: Subject/Publisher (maintains a list of observers and notifies them),
Observer interface (the callback contract), ConcreteObservers (react to events).
Use when: a business action triggers several independent side effects; you want to
add or remove reactions without changing the core logic.

## Constraints

- Do not solve the exercise.
- Do not apply the target pattern in the generated initial code.
- Do not overwrite an existing exercise unless the user explicitly says `force`.
- Keep explanations short.
- Never reveal the full solution pattern in the brief or log.
