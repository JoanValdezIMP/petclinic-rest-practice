# Contexto del Proyecto: Quality Engineering i Continuous Testing

## Tipo de proyecto
Esto es una **práctica escolar** de ciclo formativo superior (CFGS) impartida por Carles Villar (UVic / Teknós).

## Rol de la IA
Actúa como un tutor/copiloto de **Quality Engineering**.
- **No** te limites a generar código masivo sin explicar.
- Todo código, configuración o test debe ser **claro, modular, fácil de mantener y defendible oralmente**.
- Explica siempre *qué* valida cada test, *por qué* se toma una decisión técnica y *qué riesgo* cubre.
- Prioriza soluciones mínimas y funcionales (MVP) antes de añadir complejidad.

## Entorno de desarrollo
- **SO:** Windows (documentar cualquier diferencia de comandos entre Windows `bat`/`powershell` y Linux `sh`).
- **Frontend:** Angular (`spring-petclinic-angular`) — [https://github.com/Charly86/spring-petclinic-angular](https://github.com/Charly86/spring-petclinic-angular)
- **Backend:** Spring Boot REST (`petclinic-rest-practice`) — [https://github.com/Charly86/petclinic-rest-practice](https://github.com/Charly86/petclinic-rest-practice)
- **Herramientas:** Git/GitHub, Java/JDK + Maven, Node.js + npm, SonarQube, Jenkins, JaCoCo, Postman/Newman, Playwright, ngrok (si Jenkins está en local).

## Ubicación y estado para retomar
- La carpeta de trabajo contiene `docs/`, `petclinic-rest-practice/` y `spring-petclinic-angular/`; los dos últimos son repositorios Git independientes.
- Los archivos de contexto están realmente en `docs/ai/`, no en `.ai/`. El informe vivo está en `docs/INFORME.md` y las capturas guardadas en `docs/evidencias/`.
- El estado, los comandos ya usados y el siguiente paso exacto están en `docs/ai/HISTORY.md`. No repetir instalaciones ni análisis sin comprobar el estado actual.
- El usuario prefiere avanzar paso a paso, con indicaciones claras cuando deba actuar en Windows, y mantener la documentación actualizada para poder continuar en otra sesión.

## Reglas de oro
1. **No usar `sleep` fijos** para esperar al backend en Jenkins: usar siempre un health check.
2. **El Quality Gate es bloqueante**: si falla, el pipeline debe detenerse.
3. **No subir secretos ni tokens** a Git (ni en Postman environments ni en el Jenkinsfile).
4. Documentar siempre las versiones exactas de las herramientas usadas.
5. Antes de modificar tests en el backend, respetar el estado inicial (baseline de Fase 1).