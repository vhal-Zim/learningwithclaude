#!/usr/bin/env bash
set -euo pipefail

WORKSPACE_ROOT="${LEARNING_WITH_CLAUDE_ROOT:-${HOME}/learningwithclaude}"
REGISTRY_FILE="${WORKSPACE_ROOT}/exercise-progression/registry.json"

usage() {
  cat <<USAGE
Usage:
  render-exercise-report.sh [review-report.json]

Examples:
  render-exercise-report.sh
  render-exercise-report.sh exercise-progression/factory/easy/review-report.json

Environment:
  LEARNING_WITH_CLAUDE_ROOT  Optional workspace root override.
USAGE
}

fail() {
  echo "Error: $1" >&2
  exit 1
}

if [ "${1:-}" = "-h" ] || [ "${1:-}" = "--help" ]; then
  usage
  exit 0
fi

resolve_report_path() {

  if [ -n "${1:-}" ]; then
    if [[ "${1}" = /* ]]; then
      printf '%s\n' "${1}"
    else
      printf '%s\n' "${WORKSPACE_ROOT}/${1}"
    fi
    return 0
  fi

  [ -f "${REGISTRY_FILE}" ] || fail "Registry file not found: ${REGISTRY_FILE}"

  python3 - "${REGISTRY_FILE}" "${WORKSPACE_ROOT}" <<'PY'
import json
import os
import sys

registry_file = sys.argv[1]
workspace_root = sys.argv[2]

with open(registry_file, "r", encoding="utf-8") as file:
    registry = json.load(file)

current = registry.get("currentExercise") or {}
path = current.get("path")

if not path:
    raise SystemExit("Error: No current exercise path found in registry.json")

report_path = os.path.join(workspace_root, path, "review-report.json")
print(report_path)
PY
}

REPORT_FILE="$(resolve_report_path "${1:-}")"

[ -f "${REPORT_FILE}" ] || fail "Review report not found: ${REPORT_FILE}"

python3 - "${REPORT_FILE}" <<'PY'
import json
import os
import sys
from textwrap import wrap

report_file = sys.argv[1]

with open(report_file, "r", encoding="utf-8") as file:
    report = json.load(file)

def value(name, default="N/A"):
    current = report.get(name, default)
    return default if current is None else current

def title_case(text):
    return str(text).replace("_", " ").title()

def print_section(title):
    print()
    print(title)
    print("-" * len(title))

def progress_bar(percent, width=30):
    try:
        percent = int(round(float(percent)))
    except (TypeError, ValueError):
        percent = 0

    percent = max(0, min(100, percent))
    filled = int(round(width * percent / 100))
    empty = width - filled
    return "[" + "█" * filled + "░" * empty + f"] {percent}%"

def print_wrapped(prefix, text, width=88):
    text = str(text)
    lines = wrap(text, width=max(20, width - len(prefix)))
    if not lines:
        print(prefix)
        return

    print(prefix + lines[0])
    for line in lines[1:]:
        print(" " * len(prefix) + line)

pattern = title_case(value("pattern"))
level = title_case(value("level"))
result = title_case(value("result"))
status = title_case(value("status"))
completion = value("completionPercentage", 0)

print()
print("╔══════════════════════════════════════════════╗")
print("║        Design Pattern Exercise Report        ║")
print("╚══════════════════════════════════════════════╝")
print()
print(f"Exercise: {value('exerciseId')}")
print(f"Pattern : {pattern}")
print(f"Level   : {level}")
print(f"Status  : {status}")
print(f"Result  : {result}")
print()
print(progress_bar(completion))

criteria = report.get("criteria") or []
if criteria:
    print_section("Criteria")
    for item in criteria:
        name = title_case(item.get("id", "unknown"))
        score = item.get("score", 0)
        max_score = item.get("maxScore", item.get("weight", 0))
        comment = item.get("comment", "")
        print(f"- {name}: {score}/{max_score}")
        if comment:
            print_wrapped("  ", comment)

strengths = report.get("strengths") or []
if strengths:
    print_section("Strengths")
    for item in strengths:
        print_wrapped("- ", item)

recommendations = report.get("recommendations") or []
if recommendations:
    print_section("Recommendations")
    for index, item in enumerate(recommendations, start=1):
        print_wrapped(f"{index}. ", item)

tests = report.get("tests")
if isinstance(tests, dict):
    print_section("Tests")
    executed = tests.get("executed")
    passed = tests.get("passed")
    command = tests.get("command") or "N/A"
    notes = tests.get("notes") or "N/A"

    print(f"Executed: {executed}")
    print(f"Passed  : {passed}")
    print(f"Command : {command}")
    print_wrapped("Notes   : ", notes)

generated_at = report.get("generatedAt")
if generated_at:
    print()
    print(f"Generated at: {generated_at}")

print()
print(f"Report file: {os.path.abspath(report_file)}")
print()
PY
