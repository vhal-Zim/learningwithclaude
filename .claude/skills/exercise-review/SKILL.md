---
name: exercise-review
description: Review the current design pattern exercise without closing it. Use when the user wants feedback, quality analysis, and improvement recommendations before finishing.
---

# Exercise Review Skill

## Purpose

Review the current exercise without closing it.

Invocation:

```
/exercise-review
```

Optional arguments:

```
$ARGUMENTS
```

## Responsibilities

When invoked, this skill must:

1. Read `exercise-progression/registry.json`.
2. Identify the current exercise.
3. Read the exercise `manifest.json`.
4. Read `evaluation-rubric.json`.
5. Inspect the current Java code.
6. Check whether the target pattern is being applied.
7. Check whether behavior appears preserved.
8. Run tests if appropriate and safe (`cd workspace && ./mvnw test`).
9. Generate or update `review-report.json`.
10. Append a short review entry to `exercise-log.md`.
11. Update `registry.json` status to `reviewed`.
12. Append an `exercise_reviewed` event to `events.ndjson`.

## Review principles

The review must be constructive. Evaluate:

- Pattern correctness.
- Separation of responsibilities.
- Spring Boot integration.
- Code readability.
- Test quality.
- Behavior preservation.

Do not rewrite the full solution unless the user explicitly asks.

## Score rules

Use the rubric from: `exercise-progression/<pattern>/<level>/evaluation-rubric.json`

The final score must be a percentage from 0 to 100.

Recommended result mapping (review):

| Range   | Result               |
|---------|----------------------|
| 0–30    | not_started          |
| 31–69   | needs_revision       |
| 70–89   | partially_completed  |
| 90–100  | completed            |

For review only, do **not** mark the exercise as completed in `registry.json`.

## Review report format

Write: `exercise-progression/<pattern>/<level>/review-report.json`

```json
{
  "contractVersion": "1.0.0",
  "exerciseId": "<id>",
  "pattern": "<pattern>",
  "level": "<level>",
  "status": "reviewed",
  "completionPercentage": 0,
  "result": "<not_started|needs_revision|partially_completed|completed>",
  "criteria": [
    {
      "id": "pattern_applied",
      "score": 0,
      "maxScore": 30,
      "comment": ""
    },
    {
      "id": "behavior_preserved",
      "score": 0,
      "maxScore": 20,
      "comment": ""
    },
    {
      "id": "responsibility_separation",
      "score": 0,
      "maxScore": 20,
      "comment": ""
    },
    {
      "id": "spring_integration",
      "score": 0,
      "maxScore": 10,
      "comment": ""
    },
    {
      "id": "test_quality",
      "score": 0,
      "maxScore": 10,
      "comment": ""
    },
    {
      "id": "code_readability",
      "score": 0,
      "maxScore": 10,
      "comment": ""
    }
  ],
  "strengths": [],
  "recommendations": [],
  "tests": {
    "executed": false,
    "command": "",
    "passed": null,
    "notes": ""
  },
  "generatedAt": "<ISO-8601 timestamp>"
}
```

Include all criteria from the rubric. Verify that all `maxScore` values match the rubric weights.

## Exercise log update

Append to `exercise-progression/<pattern>/<level>/exercise-log.md`:

```
## <timestamp>

Status: reviewed

Summary:
- Completion estimate: <percentage>%
- <brief strength>
- <brief issue>

Next step:
- <one concrete recommendation>
```

## Event update

Append to `exercise-progression/events.ndjson`:

```json
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_reviewed","exerciseId":"<id>","pattern":"<pattern>","level":"<level>","completionPercentage":<number>}
```

## Response format

Respond with:

```
Exercise reviewed.

Completion: <percentage>%
Result: <result>

Strengths:
- ...

Recommendations:
- ...

Next step:
- ...
```

## Constraints

- Do not mark as completed.
- Do not pause the exercise.
- Do not overwrite the exercise brief.
- Do not generate unrelated code.
- Keep the feedback practical.
