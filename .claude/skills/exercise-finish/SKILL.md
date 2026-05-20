---
name: exercise-finish
description: Finish the current design pattern exercise, evaluate the final solution, update logs, and generate a completion report.
---

# Exercise Finish Skill

## Purpose

Finalize and evaluate the current design pattern exercise.

Invocation:

```
/exercise-finish
```

Optional arguments:

```
$ARGUMENTS
```

## Responsibilities

When invoked, this skill must:

1. Read `exercise-progression/registry.json`.
2. Identify the current exercise.
3. Read `manifest.json`.
4. Read `evaluation-rubric.json`.
5. Inspect the Java code inside `workspace/`.
6. Run tests if appropriate and safe (see Java version instructions below).
7. Evaluate the implementation against the rubric.
8. Generate or update `review-report.json`.
9. Append a final entry to `exercise-log.md`.
10. Update `registry.json`.
11. Append an `exercise_completed` or `state_validation_failed` event to `events.ndjson`.
12. If available, run `scripts/render-exercise-report.sh` to display the final report.

## Running tests

The Spring Boot project requires Java 17. The system default may be Java 11.
Always set `JAVA_HOME` explicitly before running Maven:

```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
cd workspace && ./mvnw test
```

To run only the exercise-specific tests and avoid unrelated failures (e.g. missing database config):

```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
cd workspace && ./mvnw test -Dtest=<TestClassName>
```

If the above path does not exist, check available Java installations with:

```bash
update-alternatives --list java
```

Document in the report if tests could not be run and why.

## Completion criteria

The exercise can only be marked as **completed** when ALL of the following are true:

- The target pattern is applied correctly.
- The original behavior is preserved.
- Responsibilities are cleaner than in the initial implementation.
- Tests pass or the reason for not running them is clearly documented.
- The solution does not introduce unnecessary complexity.
- Score is **90 or higher**.

## Score rules

Use the rubric from: `exercise-progression/<pattern>/<level>/evaluation-rubric.json`

Recommended final mapping:

| Range   | Result               |
|---------|----------------------|
| 0–30    | failed               |
| 31–69   | needs_revision       |
| 70–89   | partially_completed  |
| 90–100  | completed            |

Only mark `registry.json` as `completed` if the final result is `completed`.

If the result is below 90, mark the status as `reviewed` or `failed` depending on severity. Keep the exercise active so the user can continue working on it.

## Review report format

Write or update: `exercise-progression/<pattern>/<level>/review-report.json`

```json
{
  "contractVersion": "1.0.0",
  "exerciseId": "<id>",
  "pattern": "<pattern>",
  "level": "<level>",
  "status": "<completed|reviewed|failed>",
  "completionPercentage": 0,
  "result": "<failed|needs_revision|partially_completed|completed>",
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

## Exercise log final entry

Append to `exercise-progression/<pattern>/<level>/exercise-log.md`:

```
## <timestamp>

Status: completed|reviewed|failed

Summary:
- Final completion estimate: <percentage>%
- <main strength>
- <main issue if any>

Final recommendation:
- <brief recommendation>
```

## Registry update

If completed:

```json
{
  "currentExercise": {
    "status": "completed",
    "updatedAt": "<timestamp>"
  }
}
```

- Add the exercise ID to `completedExercises` if missing.
- Remove it from `pausedExercises` if present.
- Update `summary` counters consistently.
- Set `lastReview` to the current timestamp.

If not completed, keep the current exercise active with status `reviewed` or `failed`.

## Event update

If completed:

```json
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_completed","exerciseId":"<id>","pattern":"<pattern>","level":"<level>","completionPercentage":<number>}
```

If failed due to invalid state:

```json
{"timestamp":"<ISO-8601 timestamp>","eventType":"state_validation_failed","exerciseId":"<id>","reason":"<reason>"}
```

## Render report

After updating all state, run the render script if available:

```bash
scripts/render-exercise-report.sh
```

This displays a formatted summary of the final report.

## Response format

Respond with:

```
Exercise finished.

Pattern: <Pattern Name>
Level: <level>
Completion: <percentage>%
Result: <result>

Quality summary:
- ...

Recommendations:
- ...

Report:
- exercise-progression/<pattern>/<level>/review-report.json
```

## Constraints

- Do not silently mark low-quality work as completed.
- Do not invent test results.
- If tests cannot be run, say so and document it in the report.
- Do not delete exercise files.
- Do not modify Java code unless the user explicitly asks.
