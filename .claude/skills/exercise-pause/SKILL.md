---
name: exercise-pause
description: Pause the current design pattern exercise and append a short progress update to the exercise log.
---

# Exercise Pause Skill

## Purpose

Pause the current exercise and record a brief progress update.

Invocation:

```
/exercise-pause
```

Optional arguments:

```
$ARGUMENTS
```

## Responsibilities

When invoked, this skill must:

1. Read `exercise-progression/registry.json`.
2. Identify `currentExercise`.
3. If there is no current exercise, explain that no active exercise was found and stop.
4. Inspect the current code briefly (do not evaluate deeply).
5. Append a short pause entry to the current `exercise-log.md`.
6. Update `registry.json` status to `paused`.
7. Add the exercise ID to `pausedExercises` if missing.
8. Append an `exercise_paused` event to `events.ndjson`.

## Pause log format

Append to: `exercise-progression/<pattern>/<level>/exercise-log.md`

```
## <timestamp>

Status: paused

Summary:
- <brief statement about current progress>
- <brief statement about what changed>
- <brief statement about what remains>

Next step:
- <one concrete next step>
```

## Registry update

Set in `exercise-progression/registry.json`:

```json
{
  "currentExercise": {
    "status": "paused",
    "updatedAt": "<timestamp>"
  }
}
```

Increment or maintain `summary.paused` consistently.

## Event update

Append to `exercise-progression/events.ndjson`:

```json
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_paused","exerciseId":"<id>","pattern":"<pattern>","level":"<level>"}
```

## Response format

Respond with:

```
Exercise paused.

Pattern: <Pattern Name>
Level: <level>

Saved progress:
- <short summary>

Next step:
- <one recommendation>
```

## Constraints

- Do not evaluate the exercise deeply.
- Do not generate a score.
- Do not mark the exercise as completed.
- Do not modify Java code.
- Keep the response brief.
