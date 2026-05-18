Estoy trabajando en un proyecto local llamado `learningwithclaude`, ubicado en:

$HOME/learningwithclaude

Quiero que revises, corrijas, completes y mejores la implementación actual. No quiero que rehagas todo desde cero salvo que encuentres errores estructurales importantes. Primero inspeccioná los archivos existentes y luego aplicá cambios necesarios de forma incremental.

Objetivo general del proyecto
=============================

Este proyecto es un laboratorio local para aprender patrones de diseño en Java/Spring Boot usando Claude Code como asistente educativo.

La idea es que Claude Code pueda generar ejercicios progresivos de refactorización. Cada ejercicio debe crear código inicial dentro de un proyecto Spring Boot, pero ese código inicial NO debe implementar el patrón de diseño objetivo. En cambio, debe contener un problema de diseño que el usuario tenga que refactorizar aplicando ese patrón.

Patrones a practicar
====================

Hay 3 categorías:

1. Creational Patterns
   - Singleton
   - Builder
   - Factory

2. Structural Patterns
   - Facade
   - Adapter

3. Behavioral Patterns
   - Strategy
   - Observer

Cada patrón debe tener 3 ejercicios:

- easy
- medium
- hard

Total esperado:

7 patrones x 3 niveles = 21 ejercicios

Decisión arquitectónica
=======================

La raíz canónica del proyecto es:

$HOME/learningwithclaude

El estado del progreso vive en:

exercise-progression/

Las skills de Claude Code viven en:

.claude/skills/

Los scripts auxiliares viven en:

scripts/

El archivo de instrucciones raíz para Claude Code es:

CLAUDE.md

La arquitectura buscada es:

learningwithclaude/
  CLAUDE.md
  pom.xml
  src/
    main/java/
    test/java/
  .claude/
    skills/
      exercise-bootstrap/
        SKILL.md
      exercise-generate/
        SKILL.md
      exercise-pause/
        SKILL.md
      exercise-review/
        SKILL.md
      exercise-finish/
        SKILL.md
  exercise-progression/
    registry.json
    curriculum.json
    events.ndjson
    templates/
      manifest.template.json
    singleton/
    builder/
    factory/
    facade/
    adapter/
    strategy/
    observer/
  scripts/
    render-exercise-report.sh
    validate-exercise-state.sh

Si algún archivo falta, crealo. Si existe, revisalo y corregilo sin perder información útil.

Archivos ya creados o esperados
===============================

Actualmente deberían existir o deben ser creados si faltan:

1. exercise-progression/registry.json

Debe representar el estado global actual del aprendizaje.

Estructura esperada:

{
  "contractVersion": "1.0.0",
  "workspaceRoot": "$HOME/learningwithclaude",
  "stateDirectory": "exercise-progression",
  "currentExercise": {
    "id": null,
    "pattern": null,
    "category": null,
    "level": null,
    "status": "none",
    "path": null,
    "startedAt": null,
    "updatedAt": null
  },
  "summary": {
    "totalExercises": 21,
    "generated": 0,
    "inProgress": 0,
    "paused": 0,
    "completed": 0,
    "reviewed": 0
  },
  "completedExercises": [],
  "pausedExercises": [],
  "lastReview": null
}

Estados válidos:

none
generated
in_progress
paused
reviewed
completed
abandoned
failed

Reglas:
- No debe contener documentación extensa.
- Debe reflejar el último estado conocido.
- Se actualiza cada vez que se genera, pausa, revisa o finaliza un ejercicio.
- Debe mantenerse sincronizado con events.ndjson.

2. exercise-progression/curriculum.json

Debe definir el plan de aprendizaje.

Estructura esperada:

{
  "contractVersion": "1.0.0",
  "language": "java",
  "framework": "spring-boot",
  "buildTool": "maven",
  "javaVersion": "17",
  "totalExercises": 21,
  "patterns": [
    {
      "id": "singleton",
      "name": "Singleton",
      "category": "creational",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "builder",
      "name": "Builder",
      "category": "creational",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "factory",
      "name": "Factory",
      "category": "creational",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "facade",
      "name": "Facade",
      "category": "structural",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "adapter",
      "name": "Adapter",
      "category": "structural",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "strategy",
      "name": "Strategy",
      "category": "behavioral",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "observer",
      "name": "Observer",
      "category": "behavioral",
      "levels": ["easy", "medium", "hard"]
    }
  ],
  "validCategories": [
    "creational",
    "structural",
    "behavioral"
  ],
  "validLevels": [
    "easy",
    "medium",
    "hard"
  ],
  "validStatuses": [
    "none",
    "generated",
    "in_progress",
    "paused",
    "reviewed",
    "completed",
    "abandoned",
    "failed"
  ]
}

3. exercise-progression/events.ndjson

Debe existir aunque esté vacío.

Formato:

{"timestamp":"<ISO-8601 timestamp>","eventType":"workspace_bootstrapped","workspaceRoot":"<absolute path>"}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_generated","exerciseId":"factory-easy-001","pattern":"factory","level":"easy"}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_paused","exerciseId":"factory-easy-001","pattern":"factory","level":"easy"}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_reviewed","exerciseId":"factory-easy-001","pattern":"factory","level":"easy","completionPercentage":78}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_completed","exerciseId":"factory-easy-001","pattern":"factory","level":"easy","completionPercentage":95}

Eventos válidos:

workspace_bootstrapped
exercise_generated
exercise_started
exercise_paused
exercise_reviewed
exercise_completed
exercise_abandoned
state_validation_failed

4. exercise-progression/templates/manifest.template.json

Debe servir como plantilla para crear el manifest de cada ejercicio.

Estructura esperada:

{
  "contractVersion": "1.0.0",
  "id": "{{pattern}}-{{level}}-001",
  "pattern": "{{pattern}}",
  "patternName": "{{patternName}}",
  "category": "{{category}}",
  "level": "{{level}}",
  "status": "generated",
  "title": "{{title}}",
  "objective": "{{objective}}",
  "rules": {
    "initialCodeMustNotUseTargetPattern": true,
    "userMustRefactorCode": true,
    "agentMustNotSolveExerciseAutomatically": true,
    "agentCanProvideHints": true,
    "agentCanReviewCode": true,
    "agentCanGenerateTests": true
  },
  "springProject": {
    "expectedRoot": "{{workspaceRoot}}",
    "sourceRoot": "src/main/java",
    "testRoot": "src/test/java"
  },
  "exerciseState": {
    "path": "exercise-progression/{{pattern}}/{{level}}",
    "briefPath": "exercise-progression/{{pattern}}/{{level}}/exercise-brief.md",
    "logPath": "exercise-progression/{{pattern}}/{{level}}/exercise-log.md",
    "rubricPath": "exercise-progression/{{pattern}}/{{level}}/evaluation-rubric.json",
    "reviewReportPath": "exercise-progression/{{pattern}}/{{level}}/review-report.json"
  },
  "generatedFiles": [],
  "modifiedFiles": [],
  "forbiddenInitialImplementations": [
    "{{patternName}}"
  ],
  "expectedRefactorSignals": [],
  "createdAt": "{{createdAt}}",
  "updatedAt": "{{updatedAt}}"
}

Estructura de cada ejercicio generado
=====================================

Cada ejercicio debe vivir en:

exercise-progression/<pattern>/<level>/

Ejemplo:

exercise-progression/factory/easy/

Y debe contener:

manifest.json
exercise-brief.md
exercise-log.md
evaluation-rubric.json
review-report.json

manifest.json
-------------

Debe describir el ejercicio generado, archivos modificados, patrón objetivo, reglas y paths.

Ejemplo:

{
  "contractVersion": "1.0.0",
  "id": "factory-easy-001",
  "pattern": "factory",
  "patternName": "Factory",
  "category": "creational",
  "level": "easy",
  "status": "generated",
  "title": "Notification channel creation refactor",
  "objective": "Refactor a notification flow where object creation and channel selection are coupled inside one service.",
  "rules": {
    "initialCodeMustNotUseTargetPattern": true,
    "userMustRefactorCode": true,
    "agentMustNotSolveExerciseAutomatically": true,
    "agentCanProvideHints": true,
    "agentCanReviewCode": true,
    "agentCanGenerateTests": true
  },
  "springProject": {
    "expectedRoot": "$HOME/learningwithclaude",
    "sourceRoot": "src/main/java",
    "testRoot": "src/test/java"
  },
  "exerciseState": {
    "path": "exercise-progression/factory/easy",
    "briefPath": "exercise-progression/factory/easy/exercise-brief.md",
    "logPath": "exercise-progression/factory/easy/exercise-log.md",
    "rubricPath": "exercise-progression/factory/easy/evaluation-rubric.json",
    "reviewReportPath": "exercise-progression/factory/easy/review-report.json"
  },
  "generatedFiles": [
    "src/main/java/com/example/demo/notification/NotificationService.java"
  ],
  "modifiedFiles": [],
  "forbiddenInitialImplementations": [
    "Factory",
    "Factory Method",
    "Abstract Factory"
  ],
  "expectedRefactorSignals": [
    "Object creation moved out of the main service",
    "Conditionals reduced or isolated",
    "New notification types can be added with less service modification"
  ],
  "createdAt": "<ISO-8601 timestamp>",
  "updatedAt": "<ISO-8601 timestamp>"
}

exercise-brief.md
-----------------

Debe explicar el ejercicio sin dar la solución completa.

Estructura esperada:

# <Pattern Name> - <Level>

## Goal

## Context

## What you should detect

## Expected direction

## Rules

## How to run

Reglas:
- No incluir la solución final.
- No implementar el patrón dentro del brief.
- Orientar al usuario con pistas breves.

exercise-log.md
---------------

Debe ser append-only. No se debe borrar historial.

Formato esperado:

# Exercise Log

## <timestamp>

Status: generated

Summary:
- Initial exercise generated.
- The code intentionally does not apply the target pattern.
- The user must refactor the code.

Next step:
- Identify the design smell and propose the refactor.

Cuando se pause:

## <timestamp>

Status: paused

Summary:
- <brief current progress>
- <brief changes>
- <brief remaining work>

Next step:
- <one concrete recommendation>

Cuando se revise:

## <timestamp>

Status: reviewed

Summary:
- Completion estimate: <percentage>%
- <brief strength>
- <brief issue>

Next step:
- <one recommendation>

Cuando finalice:

## <timestamp>

Status: completed|reviewed|failed

Summary:
- Final completion estimate: <percentage>%
- <main strength>
- <main issue if any>

Final recommendation:
- <brief recommendation>

evaluation-rubric.json
----------------------

Debe existir por ejercicio.

Estructura:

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

La suma de weights debe ser 100.

review-report.json
------------------

Lo generan exercise-review o exercise-finish.

Estructura:

{
  "contractVersion": "1.0.0",
  "exerciseId": "<id>",
  "pattern": "<pattern>",
  "level": "<level>",
  "status": "reviewed|completed|failed",
  "completionPercentage": 0,
  "result": "not_started|needs_revision|partially_completed|completed|failed",
  "criteria": [
    {
      "id": "pattern_applied",
      "score": 0,
      "maxScore": 30,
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

Mapeo sugerido para review:

0-30: not_started
31-69: needs_revision
70-89: partially_completed
90-100: completed

Mapeo sugerido para finish:

0-30: failed
31-69: needs_revision
70-89: partially_completed
90-100: completed

Solo marcar registry.json como completed si completionPercentage >= 90 y el patrón objetivo está correctamente aplicado.

Skills existentes esperadas
===========================

Deben existir estas skills en:

.claude/skills/

1. exercise-bootstrap
---------------------

Path:

.claude/skills/exercise-bootstrap/SKILL.md

Responsabilidad:

- Preparar o validar el workspace.
- Verificar exercise-progression.
- Verificar registry.json.
- Verificar curriculum.json.
- Crear events.ndjson si falta.
- Detectar si existe un proyecto Spring Boot.
- No generar ejercicios.
- No modificar Java.
- No sobrescribir estado existente.

Respuesta esperada:

Workspace bootstrap completed.

Status:
- Registry: found|created
- Curriculum: found|created
- Events log: found|created
- Spring Boot project: detected|missing

Next step:
- Use /exercise-generate <pattern> <level>

2. exercise-generate
--------------------

Path:

.claude/skills/exercise-generate/SKILL.md

Uso:

/exercise-generate factory easy
/exercise-generate strategy hard

Responsabilidad:

- Parsear patrón y nivel.
- Validar contra curriculum.json.
- Crear exercise-progression/<pattern>/<level>.
- Crear manifest.json.
- Crear exercise-brief.md.
- Crear exercise-log.md.
- Crear evaluation-rubric.json.
- Generar código Spring Boot intencionalmente refactorizable.
- El código inicial NO debe implementar el patrón objetivo.
- Actualizar registry.json.
- Agregar evento exercise_generated en events.ndjson.

Reglas del código generado:

- Java en inglés.
- Métodos public con Javadoc corto y conciso en inglés.
- Evitar clases internas salvo que sean realmente necesarias.
- Código simple y compilable cuando sea posible.
- No usar el patrón objetivo inicialmente.
- El problema debe ser claro y refactorizable.

Implementaciones prohibidas inicialmente:

Singleton:
- private static instance
- getInstance()
- enum singleton

Builder:
- Builder class
- builder()
- fluent construction API

Factory:
- Factory class
- Factory Method
- Abstract Factory

Facade:
- Facade class
- single orchestration interface hiding subsystems

Adapter:
- Adapter class
- target interface wrapping incompatible class

Strategy:
- Strategy interface
- interchangeable algorithm implementations
- strategy map

Observer:
- Observer interface
- Publisher/Subscriber abstraction
- event listener registry

Ideas de ejercicios:

Singleton:
- Múltiples servicios instancian manualmente una misma configuración, cache o reader.

Builder:
- DTO o request compleja creada con constructor largo o setters repetidos.

Factory:
- Servicio con condicionales para crear/elegir comportamientos concretos.

Facade:
- Controller coordinando demasiados servicios directamente.

Adapter:
- Respuesta externa o legacy transformada manualmente en varios lugares.

Strategy:
- Servicio con múltiples algoritmos por condicional.

Observer:
- Acción de negocio que dispara efectos secundarios directamente en el mismo método.

Dificultades:

Easy:
- 2 a 4 clases.
- Smell muy obvio.
- Spring mínimo.
- Tests simples.

Medium:
- 4 a 7 clases.
- Estructura service/controller más realista.
- Algo de duplicación o acoplamiento.
- Tests cubren comportamiento principal.

Hard:
- 7+ clases.
- Más reglas de negocio.
- Varias decisiones de refactorización.
- Tests deben detectar regresiones.

3. exercise-pause
-----------------

Path:

.claude/skills/exercise-pause/SKILL.md

Responsabilidad:

- Leer registry.json.
- Encontrar currentExercise.
- Si no hay ejercicio activo, informar claramente.
- Inspeccionar brevemente el código actual.
- Agregar entrada breve en exercise-log.md.
- Cambiar status a paused.
- Agregar ID a pausedExercises si no existe.
- Agregar evento exercise_paused.

No debe:
- Evaluar profundo.
- Puntuar.
- Marcar completed.
- Modificar Java.

4. exercise-review
------------------

Path:

.claude/skills/exercise-review/SKILL.md

Responsabilidad:

- Leer registry.json.
- Leer manifest.json.
- Leer evaluation-rubric.json.
- Inspeccionar código Java.
- Ver si el patrón está aplicado.
- Ver si el comportamiento se preserva.
- Ejecutar tests si es seguro.
- Generar o actualizar review-report.json.
- Agregar entrada en exercise-log.md.
- Cambiar status a reviewed.
- Agregar evento exercise_reviewed.

No debe:
- Marcar como completed.
- Reescribir la solución completa salvo pedido explícito.
- Pausar ejercicio.
- Sobrescribir brief.

5. exercise-finish
------------------

Path:

.claude/skills/exercise-finish/SKILL.md

Responsabilidad:

- Leer registry.json.
- Leer manifest.json.
- Leer evaluation-rubric.json.
- Inspeccionar código.
- Ejecutar tests si es seguro.
- Generar o actualizar review-report.json.
- Agregar entrada final en exercise-log.md.
- Actualizar registry.json.
- Agregar evento exercise_completed si corresponde.
- Ejecutar scripts/render-exercise-report.sh si existe.

Solo debe marcar completed si:

- El patrón está correctamente aplicado.
- El comportamiento original se preserva.
- Tests pasan o se documenta claramente por qué no se pudieron correr.
- La separación de responsabilidades mejoró.
- La solución no agregó complejidad innecesaria.
- Score >= 90.

CLAUDE.md raíz
==============

Debe existir en:

CLAUDE.md

Debe funcionar como memoria/instrucción persistente del proyecto. Revisalo y mejoralo si hace falta.

Debe incluir:

- propósito del proyecto
- workspace canónico
- contrato de estado
- reglas de generación
- reglas de review
- reglas de finish
- reglas de Java/Spring Boot
- prohibiciones por patrón
- workflow recomendado
- referencia a scripts/render-exercise-report.sh

Workflow recomendado:

/exercise-bootstrap
/exercise-generate <pattern> <level>
/exercise-review
/exercise-pause
/exercise-finish

Scripts
=======

1. scripts/render-exercise-report.sh

Debe existir y ser ejecutable.

Responsabilidad:

- Leer review-report.json.
- Si no se pasa argumento, usar registry.json para encontrar currentExercise.path y buscar review-report.json.
- Si se pasa argumento relativo, resolverlo desde workspace root.
- Si se pasa argumento absoluto, usarlo directamente.
- Mostrar reporte bonito con:
  - exerciseId
  - pattern
  - level
  - status
  - result
  - barra de progreso
  - criteria
  - strengths
  - recommendations
  - tests si existen
  - generatedAt si existe
  - path absoluto del reporte

Debe funcionar así:

scripts/render-exercise-report.sh

scripts/render-exercise-report.sh exercise-progression/factory/easy/review-report.json

Debe aceptar:

--help
-h

2. scripts/validate-exercise-state.sh

Si no existe, crealo.

Responsabilidad:

- Validar que registry.json exista y sea JSON válido.
- Validar que curriculum.json exista y sea JSON válido.
- Validar que events.ndjson exista.
- Validar que todos los eventos de events.ndjson sean JSON válido línea por línea, ignorando líneas vacías.
- Validar que totalExercises sea 21.
- Validar que existan los 7 patrones esperados.
- Validar que cada patrón tenga levels easy, medium, hard.
- Si currentExercise.path no es null, validar que exista la carpeta.
- Si hay manifest.json en currentExercise.path, validarlo.
- Si hay evaluation-rubric.json, validar que la suma de weights sea 100.
- Si hay review-report.json, validarlo.
- Salir con código 0 si todo está correcto.
- Salir con código distinto de 0 si hay errores.
- Mostrar mensajes claros y breves.

Salida deseada:

State validation completed.

Status:
- Registry: valid
- Curriculum: valid
- Events: valid
- Current exercise: valid|none
- Rubric: valid|missing|not applicable

Si hay errores:

State validation failed.

Errors:
- ...

Conexión entre scripts y skills
===============================

exercise-finish debe usar render-exercise-report.sh si está disponible.

exercise-bootstrap o las skills pueden recomendar validate-exercise-state.sh.

No quiero que los scripts decidan calidad de código. La calidad la evalúa Claude en exercise-review o exercise-finish.

Los scripts solo deben:
- renderizar reportes
- validar consistencia de estado

Spring Boot CLI / generación de proyecto
========================================

Ya instalé Spring CLI con SDKMAN.

Hay o puede haber un script llamado springnew que genera un proyecto Spring Boot con:

spring init \
  --dependencies=web,data-jpa,postgresql,lombok \
  --build=maven \
  --java-version=17 \
  --group-id=com.example \
  --artifact-id=<project-name> \
  --name=<project-name> \
  --package-name=com.example.<package-suffix> \
  <project-name>

Ese script debe:

- pedir nombre del proyecto
- convertirlo a artifactId válido
- validar que Spring CLI exista
- si Spring CLI no existe, fallar con mensaje claro y recomendación breve para instalarlo con SDKMAN
- crear el proyecto
- entrar en la carpeta generada o indicar cómo correrlo

No modifiques este script salvo que exista en el repo y tenga errores obvios.

Decisión pendiente importante:

La arquitectura actual asume que $HOME/learningwithclaude también puede ser el proyecto Spring Boot raíz. Pero si el script springnew genera una subcarpeta, hay que decidir si:
A) learningwithclaude será también el proyecto Spring Boot principal, con pom.xml y src/ directamente dentro.
B) Cada ejercicio se generará dentro de un proyecto Spring Boot separado.
C) learningwithclaude será workspace raíz y habrá un subdirectorio fijo para el proyecto, por ejemplo app/ o spring-design-patterns/.

Mi preferencia actual:
A) Usar $HOME/learningwithclaude como workspace raíz y también como proyecto Spring Boot principal, siempre que no genere conflicto.

Si detectás que no hay pom.xml en la raíz, no inventes sin avisar. Reportá el estado y sugerí la opción más limpia.

Criterios de revisión que quiero que apliques ahora
===================================================

Primero inspeccioná:

- CLAUDE.md
- .claude/skills/*/SKILL.md
- exercise-progression/registry.json
- exercise-progression/curriculum.json
- exercise-progression/templates/manifest.template.json
- scripts/render-exercise-report.sh
- scripts/validate-exercise-state.sh si existe
- estructura general del repo

Después corregí:

1. Errores de sintaxis.
2. JSON inválido.
3. Shell scripts no ejecutables.
4. Inconsistencias de nombres.
5. Typos importantes.
6. Instrucciones contradictorias entre CLAUDE.md y las skills.
7. Paths incorrectos.
8. Falta de events.ndjson.
9. Falta de validate-exercise-state.sh.
10. Inconsistencias entre registry.json y curriculum.json.

También quiero que mejores:

- claridad de las skills
- robustez del contrato de estado
- consistencia de outputs
- conexión entre exercise-finish y render-exercise-report.sh
- validación de rubricas
- instrucciones para no resolver automáticamente los ejercicios

No quiero que hagas todavía
===========================

No generes ningún ejercicio real todavía, salvo que sea necesario para probar y me lo preguntes antes.

No apliques patrones de diseño en código Java todavía.

No borres archivos de progreso.

No conviertas esto todavía en plugin formal. Solo dejalo preparado para que después sea migrable.

No agregues dependencias innecesarias.

No inventes una arquitectura distinta si la actual se puede corregir.

Formato esperado de tu respuesta final
======================================

Cuando termines, quiero que me respondas con:

1. Resumen de lo que encontraste.
2. Cambios realizados.
3. Archivos modificados/creados.
4. Problemas detectados que no tocaste.
5. Cómo validar manualmente.
6. Próximo paso recomendado.

Comandos útiles para validar
============================

Usá estos cuando corresponda:

python3 -m json.tool exercise-progression/registry.json > /dev/null
python3 -m json.tool exercise-progression/curriculum.json > /dev/null
python3 -m json.tool exercise-progression/templates/manifest.template.json > /dev/null

find .claude/skills -maxdepth 2 -type f -name "SKILL.md" -print

scripts/render-exercise-report.sh --help

scripts/validate-exercise-state.sh

Si hay proyecto Spring Boot:

./mvnw test

Tono y estilo de trabajo
========================

Sé crítico pero práctico.

Prioridad:
1. Que el sistema sea consistente.
2. Que no se pierda estado.
3. Que las skills guíen bien a Claude Code.
4. Que el usuario aprenda los patrones, no que Claude haga todo.
5. Que sea fácil migrarlo luego a plugin.

Aplicá los cambios que sean seguros y necesarios. Si algo es una decisión de producto importante, dejalo documentado y preguntame antes de cambiarloEstoy trabajando en un proyecto local llamado `learningwithclaude`, ubicado en:

$HOME/learningwithclaude

Quiero que revises, corrijas, completes y mejores la implementación actual. No quiero que rehagas todo desde cero salvo que encuentres errores estructurales importantes. Primero inspeccioná los archivos existentes y luego aplicá cambios necesarios de forma incremental.

Objetivo general del proyecto
=============================

Este proyecto es un laboratorio local para aprender patrones de diseño en Java/Spring Boot usando Claude Code como asistente educativo.

La idea es que Claude Code pueda generar ejercicios progresivos de refactorización. Cada ejercicio debe crear código inicial dentro de un proyecto Spring Boot, pero ese código inicial NO debe implementar el patrón de diseño objetivo. En cambio, debe contener un problema de diseño que el usuario tenga que refactorizar aplicando ese patrón.

Patrones a practicar
====================

Hay 3 categorías:

1. Creational Patterns
   - Singleton
   - Builder
   - Factory

2. Structural Patterns
   - Facade
   - Adapter

3. Behavioral Patterns
   - Strategy
   - Observer

Cada patrón debe tener 3 ejercicios:

- easy
- medium
- hard

Total esperado:

7 patrones x 3 niveles = 21 ejercicios

Decisión arquitectónica
=======================

La raíz canónica del proyecto es:

$HOME/learningwithclaude

El estado del progreso vive en:

exercise-progression/

Las skills de Claude Code viven en:

.claude/skills/

Los scripts auxiliares viven en:

scripts/

El archivo de instrucciones raíz para Claude Code es:

CLAUDE.md

La arquitectura buscada es:

learningwithclaude/
  CLAUDE.md
  pom.xml
  src/
    main/java/
    test/java/
  .claude/
    skills/
      exercise-bootstrap/
        SKILL.md
      exercise-generate/
        SKILL.md
      exercise-pause/
        SKILL.md
      exercise-review/
        SKILL.md
      exercise-finish/
        SKILL.md
  exercise-progression/
    registry.json
    curriculum.json
    events.ndjson
    templates/
      manifest.template.json
    singleton/
    builder/
    factory/
    facade/
    adapter/
    strategy/
    observer/
  scripts/
    render-exercise-report.sh
    validate-exercise-state.sh

Si algún archivo falta, crealo. Si existe, revisalo y corregilo sin perder información útil.

Archivos ya creados o esperados
===============================

Actualmente deberían existir o deben ser creados si faltan:

1. exercise-progression/registry.json

Debe representar el estado global actual del aprendizaje.

Estructura esperada:

{
  "contractVersion": "1.0.0",
  "workspaceRoot": "$HOME/learningwithclaude",
  "stateDirectory": "exercise-progression",
  "currentExercise": {
    "id": null,
    "pattern": null,
    "category": null,
    "level": null,
    "status": "none",
    "path": null,
    "startedAt": null,
    "updatedAt": null
  },
  "summary": {
    "totalExercises": 21,
    "generated": 0,
    "inProgress": 0,
    "paused": 0,
    "completed": 0,
    "reviewed": 0
  },
  "completedExercises": [],
  "pausedExercises": [],
  "lastReview": null
}

Estados válidos:

none
generated
in_progress
paused
reviewed
completed
abandoned
failed

Reglas:
- No debe contener documentación extensa.
- Debe reflejar el último estado conocido.
- Se actualiza cada vez que se genera, pausa, revisa o finaliza un ejercicio.
- Debe mantenerse sincronizado con events.ndjson.

2. exercise-progression/curriculum.json

Debe definir el plan de aprendizaje.

Estructura esperada:

{
  "contractVersion": "1.0.0",
  "language": "java",
  "framework": "spring-boot",
  "buildTool": "maven",
  "javaVersion": "17",
  "totalExercises": 21,
  "patterns": [
    {
      "id": "singleton",
      "name": "Singleton",
      "category": "creational",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "builder",
      "name": "Builder",
      "category": "creational",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "factory",
      "name": "Factory",
      "category": "creational",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "facade",
      "name": "Facade",
      "category": "structural",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "adapter",
      "name": "Adapter",
      "category": "structural",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "strategy",
      "name": "Strategy",
      "category": "behavioral",
      "levels": ["easy", "medium", "hard"]
    },
    {
      "id": "observer",
      "name": "Observer",
      "category": "behavioral",
      "levels": ["easy", "medium", "hard"]
    }
  ],
  "validCategories": [
    "creational",
    "structural",
    "behavioral"
  ],
  "validLevels": [
    "easy",
    "medium",
    "hard"
  ],
  "validStatuses": [
    "none",
    "generated",
    "in_progress",
    "paused",
    "reviewed",
    "completed",
    "abandoned",
    "failed"
  ]
}

3. exercise-progression/events.ndjson

Debe existir aunque esté vacío.

Formato:

{"timestamp":"<ISO-8601 timestamp>","eventType":"workspace_bootstrapped","workspaceRoot":"<absolute path>"}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_generated","exerciseId":"factory-easy-001","pattern":"factory","level":"easy"}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_paused","exerciseId":"factory-easy-001","pattern":"factory","level":"easy"}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_reviewed","exerciseId":"factory-easy-001","pattern":"factory","level":"easy","completionPercentage":78}
{"timestamp":"<ISO-8601 timestamp>","eventType":"exercise_completed","exerciseId":"factory-easy-001","pattern":"factory","level":"easy","completionPercentage":95}

Eventos válidos:

workspace_bootstrapped
exercise_generated
exercise_started
exercise_paused
exercise_reviewed
exercise_completed
exercise_abandoned
state_validation_failed

4. exercise-progression/templates/manifest.template.json

Debe servir como plantilla para crear el manifest de cada ejercicio.

Estructura esperada:

{
  "contractVersion": "1.0.0",
  "id": "{{pattern}}-{{level}}-001",
  "pattern": "{{pattern}}",
  "patternName": "{{patternName}}",
  "category": "{{category}}",
  "level": "{{level}}",
  "status": "generated",
  "title": "{{title}}",
  "objective": "{{objective}}",
  "rules": {
    "initialCodeMustNotUseTargetPattern": true,
    "userMustRefactorCode": true,
    "agentMustNotSolveExerciseAutomatically": true,
    "agentCanProvideHints": true,
    "agentCanReviewCode": true,
    "agentCanGenerateTests": true
  },
  "springProject": {
    "expectedRoot": "{{workspaceRoot}}",
    "sourceRoot": "src/main/java",
    "testRoot": "src/test/java"
  },
  "exerciseState": {
    "path": "exercise-progression/{{pattern}}/{{level}}",
    "briefPath": "exercise-progression/{{pattern}}/{{level}}/exercise-brief.md",
    "logPath": "exercise-progression/{{pattern}}/{{level}}/exercise-log.md",
    "rubricPath": "exercise-progression/{{pattern}}/{{level}}/evaluation-rubric.json",
    "reviewReportPath": "exercise-progression/{{pattern}}/{{level}}/review-report.json"
  },
  "generatedFiles": [],
  "modifiedFiles": [],
  "forbiddenInitialImplementations": [
    "{{patternName}}"
  ],
  "expectedRefactorSignals": [],
  "createdAt": "{{createdAt}}",
  "updatedAt": "{{updatedAt}}"
}

Estructura de cada ejercicio generado
=====================================

Cada ejercicio debe vivir en:

exercise-progression/<pattern>/<level>/

Ejemplo:

exercise-progression/factory/easy/

Y debe contener:

manifest.json
exercise-brief.md
exercise-log.md
evaluation-rubric.json
review-report.json

manifest.json
-------------

Debe describir el ejercicio generado, archivos modificados, patrón objetivo, reglas y paths.

Ejemplo:

{
  "contractVersion": "1.0.0",
  "id": "factory-easy-001",
  "pattern": "factory",
  "patternName": "Factory",
  "category": "creational",
  "level": "easy",
  "status": "generated",
  "title": "Notification channel creation refactor",
  "objective": "Refactor a notification flow where object creation and channel selection are coupled inside one service.",
  "rules": {
    "initialCodeMustNotUseTargetPattern": true,
    "userMustRefactorCode": true,
    "agentMustNotSolveExerciseAutomatically": true,
    "agentCanProvideHints": true,
    "agentCanReviewCode": true,
    "agentCanGenerateTests": true
  },
  "springProject": {
    "expectedRoot": "$HOME/learningwithclaude",
    "sourceRoot": "src/main/java",
    "testRoot": "src/test/java"
  },
  "exerciseState": {
    "path": "exercise-progression/factory/easy",
    "briefPath": "exercise-progression/factory/easy/exercise-brief.md",
    "logPath": "exercise-progression/factory/easy/exercise-log.md",
    "rubricPath": "exercise-progression/factory/easy/evaluation-rubric.json",
    "reviewReportPath": "exercise-progression/factory/easy/review-report.json"
  },
  "generatedFiles": [
    "src/main/java/com/example/demo/notification/NotificationService.java"
  ],
  "modifiedFiles": [],
  "forbiddenInitialImplementations": [
    "Factory",
    "Factory Method",
    "Abstract Factory"
  ],
  "expectedRefactorSignals": [
    "Object creation moved out of the main service",
    "Conditionals reduced or isolated",
    "New notification types can be added with less service modification"
  ],
  "createdAt": "<ISO-8601 timestamp>",
  "updatedAt": "<ISO-8601 timestamp>"
}

exercise-brief.md
-----------------

Debe explicar el ejercicio sin dar la solución completa.

Estructura esperada:

# <Pattern Name> - <Level>

## Goal

## Context

## What you should detect

## Expected direction

## Rules

## How to run

Reglas:
- No incluir la solución final.
- No implementar el patrón dentro del brief.
- Orientar al usuario con pistas breves.

exercise-log.md
---------------

Debe ser append-only. No se debe borrar historial.

Formato esperado:

# Exercise Log

## <timestamp>

Status: generated

Summary:
- Initial exercise generated.
- The code intentionally does not apply the target pattern.
- The user must refactor the code.

Next step:
- Identify the design smell and propose the refactor.

Cuando se pause:

## <timestamp>

Status: paused

Summary:
- <brief current progress>
- <brief changes>
- <brief remaining work>

Next step:
- <one concrete recommendation>

Cuando se revise:

## <timestamp>

Status: reviewed

Summary:
- Completion estimate: <percentage>%
- <brief strength>
- <brief issue>

Next step:
- <one recommendation>

Cuando finalice:

## <timestamp>

Status: completed|reviewed|failed

Summary:
- Final completion estimate: <percentage>%
- <main strength>
- <main issue if any>

Final recommendation:
- <brief recommendation>

evaluation-rubric.json
----------------------

Debe existir por ejercicio.

Estructura:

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

La suma de weights debe ser 100.

review-report.json
------------------

Lo generan exercise-review o exercise-finish.

Estructura:

{
  "contractVersion": "1.0.0",
  "exerciseId": "<id>",
  "pattern": "<pattern>",
  "level": "<level>",
  "status": "reviewed|completed|failed",
  "completionPercentage": 0,
  "result": "not_started|needs_revision|partially_completed|completed|failed",
  "criteria": [
    {
      "id": "pattern_applied",
      "score": 0,
      "maxScore": 30,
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

Mapeo sugerido para review:

0-30: not_started
31-69: needs_revision
70-89: partially_completed
90-100: completed

Mapeo sugerido para finish:

0-30: failed
31-69: needs_revision
70-89: partially_completed
90-100: completed

Solo marcar registry.json como completed si completionPercentage >= 90 y el patrón objetivo está correctamente aplicado.

Skills existentes esperadas
===========================

Deben existir estas skills en:

.claude/skills/

1. exercise-bootstrap
---------------------

Path:

.claude/skills/exercise-bootstrap/SKILL.md

Responsabilidad:

- Preparar o validar el workspace.
- Verificar exercise-progression.
- Verificar registry.json.
- Verificar curriculum.json.
- Crear events.ndjson si falta.
- Detectar si existe un proyecto Spring Boot.
- No generar ejercicios.
- No modificar Java.
- No sobrescribir estado existente.

Respuesta esperada:

Workspace bootstrap completed.

Status:
- Registry: found|created
- Curriculum: found|created
- Events log: found|created
- Spring Boot project: detected|missing

Next step:
- Use /exercise-generate <pattern> <level>

2. exercise-generate
--------------------

Path:

.claude/skills/exercise-generate/SKILL.md

Uso:

/exercise-generate factory easy
/exercise-generate strategy hard

Responsabilidad:

- Parsear patrón y nivel.
- Validar contra curriculum.json.
- Crear exercise-progression/<pattern>/<level>.
- Crear manifest.json.
- Crear exercise-brief.md.
- Crear exercise-log.md.
- Crear evaluation-rubric.json.
- Generar código Spring Boot intencionalmente refactorizable.
- El código inicial NO debe implementar el patrón objetivo.
- Actualizar registry.json.
- Agregar evento exercise_generated en events.ndjson.

Reglas del código generado:

- Java en inglés.
- Métodos public con Javadoc corto y conciso en inglés.
- Evitar clases internas salvo que sean realmente necesarias.
- Código simple y compilable cuando sea posible.
- No usar el patrón objetivo inicialmente.
- El problema debe ser claro y refactorizable.

Implementaciones prohibidas inicialmente:

Singleton:
- private static instance
- getInstance()
- enum singleton

Builder:
- Builder class
- builder()
- fluent construction API

Factory:
- Factory class
- Factory Method
- Abstract Factory

Facade:
- Facade class
- single orchestration interface hiding subsystems

Adapter:
- Adapter class
- target interface wrapping incompatible class

Strategy:
- Strategy interface
- interchangeable algorithm implementations
- strategy map

Observer:
- Observer interface
- Publisher/Subscriber abstraction
- event listener registry

Ideas de ejercicios:

Singleton:
- Múltiples servicios instancian manualmente una misma configuración, cache o reader.

Builder:
- DTO o request compleja creada con constructor largo o setters repetidos.

Factory:
- Servicio con condicionales para crear/elegir comportamientos concretos.

Facade:
- Controller coordinando demasiados servicios directamente.

Adapter:
- Respuesta externa o legacy transformada manualmente en varios lugares.

Strategy:
- Servicio con múltiples algoritmos por condicional.

Observer:
- Acción de negocio que dispara efectos secundarios directamente en el mismo método.

Dificultades:

Easy:
- 2 a 4 clases.
- Smell muy obvio.
- Spring mínimo.
- Tests simples.

Medium:
- 4 a 7 clases.
- Estructura service/controller más realista.
- Algo de duplicación o acoplamiento.
- Tests cubren comportamiento principal.

Hard:
- 7+ clases.
- Más reglas de negocio.
- Varias decisiones de refactorización.
- Tests deben detectar regresiones.

3. exercise-pause
-----------------

Path:

.claude/skills/exercise-pause/SKILL.md

Responsabilidad:

- Leer registry.json.
- Encontrar currentExercise.
- Si no hay ejercicio activo, informar claramente.
- Inspeccionar brevemente el código actual.
- Agregar entrada breve en exercise-log.md.
- Cambiar status a paused.
- Agregar ID a pausedExercises si no existe.
- Agregar evento exercise_paused.

No debe:
- Evaluar profundo.
- Puntuar.
- Marcar completed.
- Modificar Java.

4. exercise-review
------------------

Path:

.claude/skills/exercise-review/SKILL.md

Responsabilidad:

- Leer registry.json.
- Leer manifest.json.
- Leer evaluation-rubric.json.
- Inspeccionar código Java.
- Ver si el patrón está aplicado.
- Ver si el comportamiento se preserva.
- Ejecutar tests si es seguro.
- Generar o actualizar review-report.json.
- Agregar entrada en exercise-log.md.
- Cambiar status a reviewed.
- Agregar evento exercise_reviewed.

No debe:
- Marcar como completed.
- Reescribir la solución completa salvo pedido explícito.
- Pausar ejercicio.
- Sobrescribir brief.

5. exercise-finish
------------------

Path:

.claude/skills/exercise-finish/SKILL.md

Responsabilidad:

- Leer registry.json.
- Leer manifest.json.
- Leer evaluation-rubric.json.
- Inspeccionar código.
- Ejecutar tests si es seguro.
- Generar o actualizar review-report.json.
- Agregar entrada final en exercise-log.md.
- Actualizar registry.json.
- Agregar evento exercise_completed si corresponde.
- Ejecutar scripts/render-exercise-report.sh si existe.

Solo debe marcar completed si:

- El patrón está correctamente aplicado.
- El comportamiento original se preserva.
- Tests pasan o se documenta claramente por qué no se pudieron correr.
- La separación de responsabilidades mejoró.
- La solución no agregó complejidad innecesaria.
- Score >= 90.

CLAUDE.md raíz
==============

Debe existir en:

CLAUDE.md

Debe funcionar como memoria/instrucción persistente del proyecto. Revisalo y mejoralo si hace falta.

Debe incluir:

- propósito del proyecto
- workspace canónico
- contrato de estado
- reglas de generación
- reglas de review
- reglas de finish
- reglas de Java/Spring Boot
- prohibiciones por patrón
- workflow recomendado
- referencia a scripts/render-exercise-report.sh

Workflow recomendado:

/exercise-bootstrap
/exercise-generate <pattern> <level>
/exercise-review
/exercise-pause
/exercise-finish

Scripts
=======

1. scripts/render-exercise-report.sh

Debe existir y ser ejecutable.

Responsabilidad:

- Leer review-report.json.
- Si no se pasa argumento, usar registry.json para encontrar currentExercise.path y buscar review-report.json.
- Si se pasa argumento relativo, resolverlo desde workspace root.
- Si se pasa argumento absoluto, usarlo directamente.
- Mostrar reporte bonito con:
  - exerciseId
  - pattern
  - level
  - status
  - result
  - barra de progreso
  - criteria
  - strengths
  - recommendations
  - tests si existen
  - generatedAt si existe
  - path absoluto del reporte

Debe funcionar así:

scripts/render-exercise-report.sh

scripts/render-exercise-report.sh exercise-progression/factory/easy/review-report.json

Debe aceptar:

--help
-h

2. scripts/validate-exercise-state.sh

Si no existe, crealo.

Responsabilidad:

- Validar que registry.json exista y sea JSON válido.
- Validar que curriculum.json exista y sea JSON válido.
- Validar que events.ndjson exista.
- Validar que todos los eventos de events.ndjson sean JSON válido línea por línea, ignorando líneas vacías.
- Validar que totalExercises sea 21.
- Validar que existan los 7 patrones esperados.
- Validar que cada patrón tenga levels easy, medium, hard.
- Si currentExercise.path no es null, validar que exista la carpeta.
- Si hay manifest.json en currentExercise.path, validarlo.
- Si hay evaluation-rubric.json, validar que la suma de weights sea 100.
- Si hay review-report.json, validarlo.
- Salir con código 0 si todo está correcto.
- Salir con código distinto de 0 si hay errores.
- Mostrar mensajes claros y breves.

Salida deseada:

State validation completed.

Status:
- Registry: valid
- Curriculum: valid
- Events: valid
- Current exercise: valid|none
- Rubric: valid|missing|not applicable

Si hay errores:

State validation failed.

Errors:
- ...

Conexión entre scripts y skills
===============================

exercise-finish debe usar render-exercise-report.sh si está disponible.

exercise-bootstrap o las skills pueden recomendar validate-exercise-state.sh.

No quiero que los scripts decidan calidad de código. La calidad la evalúa Claude en exercise-review o exercise-finish.

Los scripts solo deben:
- renderizar reportes
- validar consistencia de estado

Spring Boot CLI / generación de proyecto
========================================

Ya instalé Spring CLI con SDKMAN.

Hay o puede haber un script llamado springnew que genera un proyecto Spring Boot con:

spring init \
  --dependencies=web,data-jpa,postgresql,lombok \
  --build=maven \
  --java-version=17 \
  --group-id=com.example \
  --artifact-id=<project-name> \
  --name=<project-name> \
  --package-name=com.example.<package-suffix> \
  <project-name>

Ese script debe:

- pedir nombre del proyecto
- convertirlo a artifactId válido
- validar que Spring CLI exista
- si Spring CLI no existe, fallar con mensaje claro y recomendación breve para instalarlo con SDKMAN
- crear el proyecto
- entrar en la carpeta generada o indicar cómo correrlo

No modifiques este script salvo que exista en el repo y tenga errores obvios.

Decisión pendiente importante:

La arquitectura actual asume que $HOME/learningwithclaude también puede ser el proyecto Spring Boot raíz. Pero si el script springnew genera una subcarpeta, hay que decidir si:
A) learningwithclaude será también el proyecto Spring Boot principal, con pom.xml y src/ directamente dentro.
B) Cada ejercicio se generará dentro de un proyecto Spring Boot separado.
C) learningwithclaude será workspace raíz y habrá un subdirectorio fijo para el proyecto, por ejemplo app/ o spring-design-patterns/.

Mi preferencia actual:
A) Usar $HOME/learningwithclaude como workspace raíz y también como proyecto Spring Boot principal, siempre que no genere conflicto.

Si detectás que no hay pom.xml en la raíz, no inventes sin avisar. Reportá el estado y sugerí la opción más limpia.

Criterios de revisión que quiero que apliques ahora
===================================================

Primero inspeccioná:

- CLAUDE.md
- .claude/skills/*/SKILL.md
- exercise-progression/registry.json
- exercise-progression/curriculum.json
- exercise-progression/templates/manifest.template.json
- scripts/render-exercise-report.sh
- scripts/validate-exercise-state.sh si existe
- estructura general del repo

Después corregí:

1. Errores de sintaxis.
2. JSON inválido.
3. Shell scripts no ejecutables.
4. Inconsistencias de nombres.
5. Typos importantes.
6. Instrucciones contradictorias entre CLAUDE.md y las skills.
7. Paths incorrectos.
8. Falta de events.ndjson.
9. Falta de validate-exercise-state.sh.
10. Inconsistencias entre registry.json y curriculum.json.

También quiero que mejores:

- claridad de las skills
- robustez del contrato de estado
- consistencia de outputs
- conexión entre exercise-finish y render-exercise-report.sh
- validación de rubricas
- instrucciones para no resolver automáticamente los ejercicios

No quiero que hagas todavía
===========================

No generes ningún ejercicio real todavía, salvo que sea necesario para probar y me lo preguntes antes.

No apliques patrones de diseño en código Java todavía.

No borres archivos de progreso.

No conviertas esto todavía en plugin formal. Solo dejalo preparado para que después sea migrable.

No agregues dependencias innecesarias.

No inventes una arquitectura distinta si la actual se puede corregir.

Formato esperado de tu respuesta final
======================================

Cuando termines, quiero que me respondas con:

1. Resumen de lo que encontraste.
2. Cambios realizados.
3. Archivos modificados/creados.
4. Problemas detectados que no tocaste.
5. Cómo validar manualmente.
6. Próximo paso recomendado.

Comandos útiles para validar
============================

Usá estos cuando corresponda:

python3 -m json.tool exercise-progression/registry.json > /dev/null
python3 -m json.tool exercise-progression/curriculum.json > /dev/null
python3 -m json.tool exercise-progression/templates/manifest.template.json > /dev/null

find .claude/skills -maxdepth 2 -type f -name "SKILL.md" -print

scripts/render-exercise-report.sh --help

scripts/validate-exercise-state.sh

Si hay proyecto Spring Boot:

./mvnw test

Tono y estilo de trabajo
========================

Sé crítico pero práctico.

Prioridad:
1. Que el sistema sea consistente.
2. Que no se pierda estado.
3. Que las skills guíen bien a Claude Code.
4. Que el usuario aprenda los patrones, no que Claude haga todo.
5. Que sea fácil migrarlo luego a plugin.

Aplicá los cambios que sean seguros y necesarios. Si algo es una decisión de producto importante, dejalo documentado y preguntame antes de cambiarlo..
