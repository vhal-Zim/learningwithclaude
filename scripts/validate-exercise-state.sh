#!/usr/bin/env bash
set -euo pipefail

WORKSPACE_ROOT="${LEARNING_WITH_CLAUDE_ROOT:-${HOME}/learningwithclaude}"
STATE_DIR="${WORKSPACE_ROOT}/exercise-progression"
REGISTRY_FILE="${STATE_DIR}/registry.json"
CURRICULUM_FILE="${STATE_DIR}/curriculum.json"
EVENTS_FILE="${STATE_DIR}/events.ndjson"

EXPECTED_PATTERNS="singleton builder factory facade adapter strategy observer"
EXPECTED_LEVELS="easy medium hard"
EXPECTED_TOTAL=21

errors=()
has_current_exercise=false

usage() {
  cat <<USAGE
Usage:
  validate-exercise-state.sh

Environment:
  LEARNING_WITH_CLAUDE_ROOT  Optional workspace root override (default: ~/learningwithclaude).
USAGE
}

if [ "${1:-}" = "-h" ] || [ "${1:-}" = "--help" ]; then
  usage
  exit 0
fi

# --- Registry ---
if [ ! -f "${REGISTRY_FILE}" ]; then
  errors+=("Registry file not found: ${REGISTRY_FILE}")
  registry_valid=false
else
  if python3 -m json.tool "${REGISTRY_FILE}" > /dev/null 2>&1; then
    registry_valid=true
  else
    errors+=("Registry file is not valid JSON: ${REGISTRY_FILE}")
    registry_valid=false
  fi
fi

# --- Curriculum ---
if [ ! -f "${CURRICULUM_FILE}" ]; then
  errors+=("Curriculum file not found: ${CURRICULUM_FILE}")
  curriculum_valid=false
else
  if python3 -m json.tool "${CURRICULUM_FILE}" > /dev/null 2>&1; then
    curriculum_valid=true
  else
    errors+=("Curriculum file is not valid JSON: ${CURRICULUM_FILE}")
    curriculum_valid=false
  fi
fi

# --- Events ---
if [ ! -f "${EVENTS_FILE}" ]; then
  errors+=("Events file not found: ${EVENTS_FILE}")
  events_valid=false
else
  events_valid=true
  line_number=0
  while IFS= read -r line || [ -n "${line}" ]; do
    line_number=$((line_number + 1))
    trimmed="${line#"${line%%[! ]*}"}"
    trimmed="${trimmed%"${trimmed##*[! ]}"}"
    [ -z "${trimmed}" ] && continue
    if ! printf '%s' "${trimmed}" | python3 -m json.tool > /dev/null 2>&1; then
      errors+=("Invalid JSON in events.ndjson at line ${line_number}: ${trimmed}")
      events_valid=false
    fi
  done < "${EVENTS_FILE}"
fi

# --- Curriculum content checks ---
if [ "${curriculum_valid}" = "true" ]; then
  total=$(python3 -c "import json; d=json.load(open('${CURRICULUM_FILE}')); print(d.get('totalExercises', 0))" 2>/dev/null || echo "0")
  if [ "${total}" != "${EXPECTED_TOTAL}" ]; then
    errors+=("curriculum.json: totalExercises is ${total}, expected ${EXPECTED_TOTAL}")
  fi

  for pattern in ${EXPECTED_PATTERNS}; do
    found=$(python3 -c "import json; d=json.load(open('${CURRICULUM_FILE}')); ids=[p['id'] for p in d.get('patterns',[])]; print('yes' if '${pattern}' in ids else 'no')" 2>/dev/null || echo "no")
    if [ "${found}" != "yes" ]; then
      errors+=("curriculum.json: pattern '${pattern}' not found")
    else
      for level in ${EXPECTED_LEVELS}; do
        has_level=$(python3 -c "import json; d=json.load(open('${CURRICULUM_FILE}')); p=[x for x in d.get('patterns',[]) if x['id']=='${pattern}']; print('yes' if p and '${level}' in p[0].get('levels',[]) else 'no')" 2>/dev/null || echo "no")
        if [ "${has_level}" != "yes" ]; then
          errors+=("curriculum.json: pattern '${pattern}' is missing level '${level}'")
        fi
      done
    fi
  done
fi

# --- Current exercise ---
current_exercise_status="none"
if [ "${registry_valid}" = "true" ]; then
  current_path=$(python3 -c "import json; d=json.load(open('${REGISTRY_FILE}')); print(d.get('currentExercise',{}).get('path') or '')" 2>/dev/null || echo "")

  if [ -n "${current_path}" ]; then
    has_current_exercise=true
    full_path="${WORKSPACE_ROOT}/${current_path}"

    if [ ! -d "${full_path}" ]; then
      errors+=("currentExercise.path folder not found: ${full_path}")
      current_exercise_status="invalid"
    else
      current_exercise_status="valid"

      manifest="${full_path}/manifest.json"
      rubric="${full_path}/evaluation-rubric.json"
      report="${full_path}/review-report.json"

      if [ -f "${manifest}" ]; then
        if ! python3 -m json.tool "${manifest}" > /dev/null 2>&1; then
          errors+=("Invalid JSON in manifest.json: ${manifest}")
        fi
      fi

      if [ -f "${rubric}" ]; then
        rubric_sum=$(python3 -c "import json; d=json.load(open('${rubric}')); print(sum(c.get('weight',0) for c in d.get('criteria',[])))" 2>/dev/null || echo "0")
        if [ "${rubric_sum}" != "100" ]; then
          errors+=("evaluation-rubric.json: criteria weights sum to ${rubric_sum}, expected 100 (${rubric})")
        fi
        rubric_status="valid"
      else
        rubric_status="missing"
      fi

      if [ -f "${report}" ]; then
        if ! python3 -m json.tool "${report}" > /dev/null 2>&1; then
          errors+=("Invalid JSON in review-report.json: ${report}")
        fi
      fi
    fi
  fi
fi

# --- Output ---
if [ ${#errors[@]} -eq 0 ]; then
  echo "State validation completed."
  echo ""
  echo "Status:"
  echo "- Registry: $([ "${registry_valid}" = "true" ] && echo "valid" || echo "invalid")"
  echo "- Curriculum: $([ "${curriculum_valid}" = "true" ] && echo "valid" || echo "invalid")"
  echo "- Events: $([ "${events_valid}" = "true" ] && echo "valid" || echo "invalid")"
  if [ "${has_current_exercise}" = "true" ]; then
    echo "- Current exercise: ${current_exercise_status}"
    echo "- Rubric: ${rubric_status:-not applicable}"
  else
    echo "- Current exercise: none"
    echo "- Rubric: not applicable"
  fi
  exit 0
else
  echo "State validation failed."
  echo ""
  echo "Errors:"
  for err in "${errors[@]}"; do
    echo "- ${err}"
  done
  exit 1
fi
