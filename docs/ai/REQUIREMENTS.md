# Requerimientos y Checklist de Fases

## Flujo objetivo del pipeline
`Git push` -> `GitHub Webhook` -> `Jenkins Pipeline` -> Checkout -> Build + Unit Tests -> JaCoCo -> SonarQube Scan -> Quality Gate (bloqueante) -> Start Backend -> Health Check -> Postman/Newman -> Start Frontend -> Playwright Smoke E2E -> Impact Analysis (IA Headless) -> Reports/Artifacts.

## Estado a 2026-12-20 (tarde)
- **Fase 1 en curso:** baseline hecho; falta la captura «después» y revisar issues relevantes.
- **Fase 2 casi completa:** gate, tabla y preguntas hechas; bloqueo demostrado en Jenkins.
- **Fase 3 completa (interpretación ADR-006):** 139 tests, JaCoCo 91,02 % líneas / 82,08 % ramas con `jacoco:check` al 90 %; solo unitarias 56,28 %. Falta reanálisis Sonar «después» desde el pipeline.
- **Fases 4-7 verificadas en Jenkins:** build #2 desde SCM SUCCESS con todas las etapas; falta captura de la vista de etapas.
- **Fase 8 verificada:** webhook + ngrok; build #3 «Started by GitHub push». Faltan capturas.
- **Fase 9:** hecha. Build #9 SUCCESS con Gemini CLI headless; informe en evidencias/fase9-ia-build9 y valorado en INFORME. Mejora opcional: analizar desde la baseline (AI_BASE_REF).
- **Fase 10 completa en local:** PIT 75 % → 90 %, 6 supervivientes analizados; se ejecutará también en el pipeline.

## Fases obligatorias
- [x] **Fase 1 (15%):** Baseline SonarQube (frontend + backend) antes de modificar tests. Documentar Bugs, Vulnerabilities, Security Hotspots, Code Smells, Coverage, Duplicated Lines y métricas de New Code.
- [x] **Fase 2 (10%):** Quality Gate propio (New Code + Overall Code) + tabla de justificación de umbrales + respuesta a las 3 preguntas teóricas.
- [x] **Fase 3 (10%):** Tests unitarios (JUnit 5 + Mockito) en backend llegando a >= 90% de cobertura JaCoCo. Comparativa antes/después y explicación de cada test.
- [x] **Fase 4 (5%):** Jenkinsfile completo con Quality Gate bloqueante.
- [x] **Fase 5:** Arrencada automática del backend desde Jenkins + health check (sin sleep fijo).
- [x] **Fase 6 (10%):** Colección Postman (CRUD completo en 3 dominios, extracción/reutilización de IDs con variables, assertions HTTP y JSON, tiempo de respuesta justificado, >= 1 caso negativo) ejecutada con Newman (`-r cli,htmlextra`).
- [x] **Fase 7 (10%):** >= 1 smoke test E2E con Playwright validando disponibilidad e integración frontend-backend.
- [x] **Fase 8 (5%):** GitHub Webhook activo en `push` que dispare el pipeline automáticamente (evidencia de delivery OK + ejecución automática).
- [x] **Fase 9 (10%):** Impact analysis + análisis de seguridad + recomendación de tests basados en riesgo usando un agente IA en modo **headless** dentro del pipeline.
- [x] **Fase 10 (5%):** Mutation Testing (score mínimo >= 70%, recomendado >= 80%). Analizar al menos 3 mutants supervivientes, mejorar tests y reejecutar.
- [x] **Informe final (20%):** Enlaces a repos, capturas antes/después, evidencias de todas las fases, problemas encontrados, conclusiones y mejoras.