# Práctica: Quality Engineering y Continuous Testing

Informe final de la práctica (20-22 de diciembre de 2026). Cada fase recoge
lo que se hizo, cómo se comprobó y sus evidencias (carpeta `evidencias/`).
Las secciones de las fases 1 a 3 conservan el orden cronológico del trabajo:
las cifras intermedias de los primeros lotes se superan en el apartado
«Resultado final de la fase 3».

## Entrega y ubicación de los materiales

Todo el material de la entrega está publicado en el fork del backend,
https://github.com/JoanValdezIMP/petclinic-rest-practice (rama `main`):

| Entregable | Ubicación en el repositorio |
|---|---|
| Este informe (Markdown y PDF) | `docs/INFORME.md` y `docs/INFORME.pdf` |
| Capturas e informes de todas las fases | `docs/evidencias/` (los nombres empiezan por el número de fase) |
| `Jenkinsfile` completo | `Jenkinsfile` |
| Scripts del pipeline (arranque/parada de servicios, análisis IA) | `ci/` |
| Tests unitarios añadidos | `src/test/java/` |
| Colección Postman y *environment* (sin secretos) | `tests/api/` |
| Smoke test Playwright | `tests/e2e/` |
| Decisiones (ADR), requisitos e historial de trabajo | `docs/ai/` |

Frontend usado por el pipeline (sin cambios respecto al original):
https://github.com/JoanValdezIMP/spring-petclinic-angular (rama `master`).

**Aviso:** durante el trabajo, el informe y las evidencias estaban en una carpeta
local fuera del repositorio. Al terminar se copiaron a `docs/` del fork para
que todo esté en un único enlace. Antes de publicarlos se revisó que no
contuvieran tokens, claves ni contraseñas: las credenciales viven solo en el
almacén de credenciales de Jenkins. Los enlaces a ficheros de este informe
apuntan a GitHub para poder abrirlos también desde el PDF. Los informes HTML
interactivos (Playwright, PIT, Newman) se ven completos al descargar el
repositorio y abrir su `index.html`; dentro de GitHub solo se ve su código.

## Entorno y repositorios

| Elemento | Versión o referencia comprobada |
|---|---|
| Sistema operativo | Windows 11, PowerShell |
| Git | 2.53.0.windows.1 |
| Java | Eclipse Temurin 21.0.13.1 |
| Maven Wrapper del backend | 3.9.9 |
| Node.js y npm para el frontend | 18.20.8 y 10.8.2 |
| Node.js disponible para el escáner npm | 24.16.0 |
| Docker y Docker Compose | 29.10.2 y 5.8.1 |
| SonarQube Community Build | 26.12.0.136340 |
| SonarScanner for Maven | 5.9.0.7382 |
| SonarScanner for npm | 5.1.0 |
| Newman y newman-reporter-htmlextra | 6.2.3 y 1.23.1 |
| Playwright (`@playwright/test`) | 1.65.2 |
| PIT (`pitest-maven`) y plugin JUnit 5 | 1.31.0 y 1.2.3 |
| Jenkins y plugin SonarQube Scanner | 2.580.2 y 2.19.1 |
| ngrok | 3.39.11 |

El frontend utiliza Angular 16.2.1, compatible con Node 18. Esta versión de Node
ya no recibe soporte y se utiliza únicamente por compatibilidad con la práctica.
El escáner npm se ejecutó temporalmente con Node 24. El `JAVA_HOME` y la selección
de Node 18 se configuraron para la ventana de PowerShell, no de forma permanente.

| Componente | Repositorio utilizado | Rama | Revisión del baseline |
|---|---|---|---|
| Backend | https://github.com/Charly86/petclinic-rest-practice | `main` | `3517691633b6ab0f4281cf86dc4fcf281f131bb5` |
| Frontend | https://github.com/Charly86/spring-petclinic-angular | `master` | `608496a672949e6ab4ea5c4d55870fe79efbbc8d` |

Forks del alumno usados por el pipeline:
[backend](https://github.com/JoanValdezIMP/petclinic-rest-practice) (`main`) y
[frontend](https://github.com/JoanValdezIMP/spring-petclinic-angular) (`master`).

SonarQube se ejecuta en Docker y se expone solo en `localhost`. Utiliza la
base de datos integrada, adecuada para esta práctica local, no para producción.
Los datos están en el contenedor: no debe eliminarse sin haber conservado antes
las evidencias y configuraciones.

## Fase 1: baseline inicial

Fecha de análisis: 20 de diciembre de 2026. Se analizaron ambos proyectos antes
de modificar sus tests. Los nombres visibles en SonarQube y sus claves son:

| Componente | Nombre visible | Clave |
|---|---|---|
| Backend | `spring-petclinic-rest` | `petclinic-backend` |
| Frontend | `spring-petclinic-angular` | `petclinic-frontend` |

### Tests y compilación

| Componente | Resultado inicial | Informe de cobertura |
|---|---|---|
| Backend | 27 tests ejecutados; 0 fallos, errores o tests omitidos | `petclinic-rest-practice\target\site\jacoco\jacoco.xml` |
| Frontend | Compilación correcta; 43 tests ejecutados correctamente | `spring-petclinic-angular\coverage\lcov.info` |

El backend generó un informe JaCoCo XML con cobertura de líneas del **24,72 %**
(358 cubiertas de 1.448) y de ramas del **13,87 %** (48 cubiertas de 346).
El objetivo de la práctica es alcanzar al menos el 90 % de cobertura JaCoCo;
queda pendiente concretar y mantener el contador y alcance de referencia para
la comparación antes/después.

Se conservan los informes originales de [JaCoCo del backend](evidencias/fase1-backend-jacoco.xml)
y [LCOV del frontend](evidencias/fase1-frontend-lcov.info). Más adelante se
repitió el baseline del backend con los 27 tests originales y datos JaCoCo
aislados: [informe reproducido](evidencias/fase1-backend-jacoco-reproducido.xml).
Esta repetición contabilizó 361 de 1.467 líneas (24,61 %) y 48 de 346 ramas
(13,87 %). La causa de la diferencia de líneas contabilizadas respecto al primer
informe no está determinada; se utiliza la repetición para una comparación
consistente con la compilación posterior.

En el frontend, el primer intento de ejecutar Karma con cobertura falló porque
no estaba registrado el reportero `coverage`. Se utilizó el reportero
`coverage-istanbul` ya presente en el proyecto, sin modificar los tests:

```powershell
npm.cmd test -- --watch=false --browsers=ChromeHeadless --code-coverage --reporters=progress,coverage-istanbul
```

### Métricas de SonarQube: Overall Code

| Métrica mostrada | Backend | Frontend |
|---|---:|---:|
| Issues abiertos de seguridad | 18 (D) | 0 (A) |
| Issues abiertos de fiabilidad | 9 (D) | 62 (C) |
| Issues abiertos de mantenibilidad | 14 (A) | 9 (A) |
| Security Hotspots | 0 | 0 |
| Coverage | 27,0 % | 42,7 % |
| Duplicated Lines | 0,0 % | 0,9 % |

La versión usada muestra las categorías de calidad de software; sus recuentos
de issues no deben presentarse automáticamente como recuentos equivalentes de
bugs o vulnerabilidades confirmadas. La pantalla marca Security Hotspots como
obsoleta y advierte que Community Build tiene un análisis de seguridad limitado.
Un resultado de cero no demuestra que la aplicación sea segura.

La cobertura de SonarQube no debe confundirse con el porcentaje de líneas de
JaCoCo: son medidas con criterios y alcance que pueden diferir. El backend
presenta cobertura inicial baja e issues de seguridad y fiabilidad; en el
frontend destaca la cantidad de issues de fiabilidad.

Al revisar la lista inicial de SonarQube se identificaron estos ejemplos:

- **Backend, fiabilidad:** siete avisos sobre el uso del valor devuelto por
  `merge()` en repositorios JPA, incluido `JpaOwnerRepositoryImpl.java:79`.
  Ignorar el resultado puede provocar un uso incorrecto de la entidad gestionada;
  corresponde revisar cada caso antes de decidir si hay que modificarlo.
- **Backend, seguridad:** avisos para revisar la configuración de CSRF, el
  codificador de contraseñas, consultas dinámicas y CORS. Son señales para
  investigar su contexto, no vulnerabilidades confirmadas.
- **Frontend, fiabilidad y accesibilidad:** avisos sobre promesas sin manejo
  explícito y campos de formulario sin etiquetas asociadas. Pueden afectar al
  manejo de errores o a la accesibilidad; hay que verificar cada caso.

Estas observaciones provienen de los resultados del primer análisis y no
implican que ya se hayan corregido o confirmado como fallos reales.

### New Code y evidencias

En el primer análisis de cada proyecto, SonarQube indicó que las métricas de
New Code aparecerían después del segundo análisis. No hay valores iniciales de
New Code que registrar; se revisarán tras un análisis posterior.

Capturas guardadas:

- Backend: [Overall Code](evidencias/fase1-backend-overall.png) y [New Code](evidencias/fase1-backend-new-code.png).
- Frontend: [Overall Code](evidencias/fase1-frontend-overall.png) y [New Code](evidencias/fase1-frontend-new-code.png).

**Pendiente:** investigar y priorizar los issues individuales según su contexto.
Los informes generados en las carpetas de build son locales.

## Fase 2: Quality Gate propio

Se creó `PetClinic Quality Gate` y se asoció explícitamente a los dos proyectos.
Las condiciones son las siguientes:

| Ámbito | Condición de fallo | Justificación |
|---|---|---|
| New Code | Issues > 0 | Evitar incorporar issues nuevos al código modificado. |
| New Code | Security Hotspots revisados < 100 % | Exigir la revisión de los puntos de seguridad nuevos que la versión detecte. |
| New Code | Coverage < 80 % | Exigir pruebas sobre el código nuevo sin fijar todavía el objetivo final de todo el backend. |
| New Code | Duplicated Lines > 3 % | Limitar la repetición en los cambios nuevos. |
| Overall Code | Coverage < 25 % | Fijar un suelo inicial alcanzable para ambos proyectos y detectar caídas importantes. |
| Overall Code | Duplicated Lines > 3 % | Evitar un crecimiento excesivo de la duplicación global. |
| Overall Code | Security Rating peor que D | Bloquear que la seguridad global empeore (p. ej. aparición de una vulnerabilidad de severidad alta o bloqueante, que lleva la nota a E). El backend parte de D con 18 issues de seguridad heredados: exigir A bloquearía todo cambio hasta corregirlos, por eso se fija un suelo que impide empeorar y se plantea subirlo a medida que se resuelvan. |

El 25 % es un umbral inicial de SonarQube, **no** el objetivo del 90 % de
JaCoCo. La condición de issues se aplica al código nuevo; la de Security Rating
global se añadió después de revisar el enunciado, que pide expresamente una
fila «Overall Code | Security/Issues». Ninguna de las dos garantiza que se
hayan resuelto los issues de seguridad existentes. El comportamiento de
las condiciones de cobertura y duplicación ante cambios pequeños depende de la
configuración de SonarQube. Comprobado después (fase 3): cuando el código nuevo es casi todo de test, SonarQube indica «not enough lines to compute coverage» y la condición de cobertura de New Code no se evalúa; la de duplicación sí (0,0 % sobre 2,2k líneas nuevas).

### Preguntas teóricas

1. **¿Por qué usar criterios distintos para New Code y Overall Code?** El código
   nuevo puede cumplir un estándar más exigente desde el inicio; el código
   heredado puede necesitar mejoras graduales para no bloquear todo el trabajo.
2. **¿Qué ocurre si solo se controla New Code?** Pueden permanecer problemas
   graves o cobertura insuficiente en el código existente sin que el gate los
   detecte mediante condiciones globales.
3. **¿Qué debe ser bloqueante?** Como mínimo, los fallos de las condiciones
   acordadas para el cambio y las condiciones globales elegidas. Además, deben
   bloquear los tests fallidos y cualquier problema de seguridad que se decida
   tratar como inaceptable. Las condiciones deben revisarse cuando mejore el
   baseline.

Capturas guardadas: [condiciones de New Code](evidencias/fase2-gate-new-code.png),
[condiciones de Overall Code](evidencias/fase2-gate-overall.png) y
[proyectos asociados](evidencias/fase2-gate-proyectos.png).
Condiciones de Overall Code tras añadir Security Rating: [captura](evidencias/fase2-gate-overall-security.png).

Tras un segundo análisis del backend, la API confirma que el gate propio está
asignado y su resultado es **OK**: cobertura global 27,0 % frente al mínimo
25 %, duplicación 0,0 % frente al máximo 3 % y 0 issues nuevos. New Code no
tenía suficientes líneas para calcular cobertura o duplicación; esas condiciones
no quedaron demostradas por esta ejecución. La prueba de bloqueo en Jenkins
se describe en la fase 4.

## Fase 3: primeras pruebas unitarias del backend

Se añadieron 10 pruebas con JUnit 5 y Mockito para `OwnerRestController`. Son
pruebas unitarias que invocan el controlador directamente: no verifican la
configuración HTTP de Spring ni la autorización, que necesitan pruebas aparte.

| Prueba | Comportamiento y riesgo cubierto |
|---|---|
| `listOwnersWithoutFilterReturnsNotFoundForEmptyResults` | Sin filtro ni resultados devuelve 404, sin consultar por apellido ni mapear datos inexistentes. |
| `listOwnersFiltersByLastNameAndMapsResults` | Con apellido usa la búsqueda filtrada y devuelve los resultados mapeados; evita entregar propietarios de otra búsqueda. |
| `getOwnerReturnsNotFoundWhenOwnerDoesNotExist` | Un identificador inexistente produce 404 y no intenta mapear un propietario ausente. |
| `getOwnerReturnsMappedOwnerWhenFound` | Un propietario encontrado produce 200 y devuelve el DTO correspondiente. |
| `addOwnerReturnsLocationOfSavedOwner` | La creación guarda el propietario y devuelve 201 con la ubicación que contiene el identificador asignado. |
| `updateOwnerDoesNotSaveWhenOwnerDoesNotExist` | Una actualización de un identificador inexistente produce 404 y no guarda datos. |
| `updateOwnerCopiesFieldsAndSavesExistingOwner` | La actualización copia nombre, dirección y teléfono y guarda la entidad existente. |
| `deleteOwnerDoesNotDeleteWhenOwnerDoesNotExist` | Una eliminación de un identificador inexistente produce 404 sin borrar nada. |
| `deleteOwnerDeletesExistingOwner` | Una eliminación válida devuelve 204 y solicita borrar el propietario encontrado. |
| `getOwnersPetReturnsOnlyAPetBelongingToThatOwner` | La consulta devuelve la mascota del propietario y responde 404 para otro identificador. |

La suite completa pasó con **37 tests** y sin fallos. La ejecución aislada de
JaCoCo produjo el siguiente resultado:

| Contador JaCoCo | Baseline reproducido, 27 tests | Parcial actual, 37 tests |
|---|---:|---:|
| Líneas | 361/1.467 = 24,61 % | 418/1.467 = 28,49 % |
| Ramas | 48/346 = 13,87 % | 63/346 = 18,21 % |

El [informe parcial](evidencias/fase3-backend-jacoco-parcial.xml) se generó con
un archivo de ejecución independiente para no acumular cobertura antigua. El
objetivo del 90 % **todavía no se ha alcanzado**. Queda pendiente seguir
añadiendo pruebas con valor, investigar el alcance de cobertura y reanalizar el
backend con SonarQube después de las modificaciones.

### Segundo lote de pruebas

Se añadieron 15 pruebas unitarias más; sus dependencias se simulan con Mockito.
Las nueve de `PetTypeRestControllerUnitTests` comprueban:

1. Lista vacía: devuelve 404 sin mapear resultados.
2. Lista con datos: devuelve 200 con los tipos mapeados.
3. Consulta inexistente: devuelve 404 sin invocar el mapeador.
4. Consulta existente: devuelve 200 y el DTO correspondiente.
5. Creación: guarda el tipo y devuelve 201 con su ubicación.
6. Actualización inexistente: devuelve 404 sin guardar.
7. Actualización existente: cambia el nombre y guarda.
8. Eliminación inexistente: devuelve 404 sin borrar.
9. Eliminación existente: solicita el borrado y devuelve 204.

Las seis de `ClinicServiceUnitTests` comprueban:

1. Un propietario inexistente comunicado por JDBC se traduce a `null`.
2. Una mascota inexistente comunicada por JPA se traduce a `null`.
3. Un fallo de base de datos distinto se propaga, sin confundirse con ausencia.
4. Un propietario encontrado se devuelve sin sustituirlo.
5. Al guardar una mascota se resuelve su tipo antes de guardarla.
6. Si falla la búsqueda del tipo, el error se propaga y no se guarda la mascota.

Estas pruebas del controlador lo invocan directamente y **no** verifican
autorización ni el transporte HTTP real. Las del servicio no verifican
transacciones ni una base de datos real.

La suite completa pasó con **52 tests**, sin fallos, errores ni omisiones
(código de salida 0). La medición aislada fue:

| Contador JaCoCo | Baseline reproducido, 27 tests | Segundo lote, 52 tests |
|---|---:|---:|
| Líneas | 361/1.467 = 24,61 % | 451/1.467 = 30,74 % |
| Ramas | 48/346 = 13,87 % | 71/346 = 20,52 % |

El [informe del segundo lote](evidencias/fase3-backend-jacoco-lote2.xml)
conserva los datos completos. El 90 % sigue pendiente y no se ha realizado
todavía un análisis SonarQube con estas nuevas pruebas.

### Tercer lote de pruebas

Se añadieron 30 pruebas: ocho del controlador de mascotas, nueve de visitas,
nueve de especialidades y cuatro de mapeadores reales. Los controladores se
prueban directamente con dependencias simuladas: se cubren listas vacías,
consultas existentes y ausentes, actualizaciones, borrados y, para visitas y
especialidades, la ubicación de los recursos creados. Las pruebas de mapeo
comprueban datos, identificadores y relaciones entre propietario, mascota y
visita, conversiones de campos de creación, valores nulos y colecciones.

Además, se añadieron cuatro pruebas de integración transaccionales que se
ejecutan en cada uno de los perfiles JDBC, JPA y Spring Data JPA, con rollback:
creación, consulta, actualización y borrado de propietarios, tipos de mascota y
especialidades; y creación y actualización de mascotas junto con gestión de
visitas. En total son doce ejecuciones de integración nuevas. No verifican el
transporte HTTP ni la autorización.

La suite completa pasó con **94 tests**, sin fallos, errores ni omisiones
(código de salida 0). El [informe del tercer lote](evidencias/fase3-backend-jacoco-lote3.xml)
contabiliza **1.032/1.448 líneas (71,27 %)** y **190/346 ramas (54,91 %)**.
El total de líneas cambió de 1.467 a 1.448 frente al segundo lote. Se
observaron diferencias de líneas por clase, incluidas clases generadas, pero
no se ha determinado la causa; por ello la comparación de porcentajes es
orientativa. No se han añadido exclusiones de cobertura. Sigue pendiente el
objetivo del 90 % y un nuevo análisis SonarQube.

**Incidencia abierta:** en el primer intento de las pruebas de integración,
con el perfil Spring Data JPA, crear una mascota y una visita, actualizar la
visita, borrarla y luego borrar la mascota dentro de la misma transacción
provocó `ObjectOptimisticLockingFailureException` / `StaleObjectStateException`
para la visita al borrar la mascota. JDBC y JPA superaron ese flujo. Los
repositorios de Spring Data realizan borrados masivos y también llaman a
`em.remove` para entidades gestionadas; es una posible causa que requiere
confirmación. No se modificó código de producción. La suite verde actual no
incluye el último borrado de mascota de ese flujo, por lo que **no demuestra
que el problema esté resuelto**. Reproducir e investigar antes de cerrarlo.

Para reproducir la medición actual desde el directorio del backend, con
`JAVA_HOME` configurado:

```powershell
.\mvnw.cmd test jacoco:report "-Djacoco.destFile=target\jacoco-phase3-batch3.exec" "-Djacoco.dataFile=target\jacoco-phase3-batch3.exec" "-Djacoco.append=false"
```

El baseline reproducido se conservó antes de ampliar los tests de integración.
Para repetirlo es necesario recuperar los tests originales en una copia
aislada; excluir solamente las clases unitarias añadidas ya no es suficiente.

### Resultado aislado y comparación homogénea

Para evitar interferencias entre compilaciones, se prepararon dos copias
locales fuera del workspace de VS Code: una del commit baseline
`3517691633b6ab0f4281cf86dc4fcf281f131bb5` y otra del código actual. En ambas
se ejecutó Maven con el mismo JDK y un archivo JaCoCo independiente. No se
añadieron exclusiones nuevas; se mantuvo la configuración existente del proyecto.

| Medida | Baseline: suite original | Actual: suite completa |
|---|---:|---:|
| Tests | 27 | 124 |
| Líneas | 358/1.448 = 24,72 % | 1.311/1.448 = **90,54 %** |
| Ramas | 48/346 = 13,87 % | 280/346 = 80,92 % |

Las 124 pruebas pasaron sin fallos, errores ni omisiones. La suite combina
pruebas unitarias, de integración y de contexto: **el 90,54 % no corresponde
solo a unitarias**. Para aclararlo, se ejecutó por separado una selección de
82 pruebas unitarias, que pasó con 736/1.448 líneas (**50,83 %**) y 204/346
ramas (**58,96 %**). Esta selección deja fuera las pruebas de integración y
las pruebas originales de contexto/controlador. Es necesario verificar si el
enunciado acepta cobertura combinada; si exige 90 % exclusivamente con
unitarias, ese requisito aún no se cumple.

Evidencias: [baseline aislado](evidencias/fase1-backend-jacoco-aislado.xml),
[suite completa aislada](evidencias/fase3-backend-jacoco-aislado.xml) y
[selección de unitarias](evidencias/fase3-backend-jacoco-solo-unitarias.xml).

Los lotes adicionales comprueban:

- Propietarios: creación de mascota y visita con identificador y ubicación
  correctos; actualización de mascota y ausencia de escrituras si falta el
  propietario o la mascota.
- Usuario y roles: rechazo de usuarios sin roles, prefijo `ROLE_`, relación
  con el usuario y persistencia JDBC con sustitución de roles al actualizar.
- Mapeadores: conversión bidireccional de usuarios, roles, tipos de mascota,
  especialidades y veterinarios, incluyendo IDs, colecciones y nulos.
- Modelos: búsqueda de mascotas sin distinguir mayúsculas, exclusión de
  mascotas nuevas, orden y protección de listas de mascotas y visitas.
- Errores: IDs incompatibles, campos inválidos y respuestas de excepciones.
- Monitorización: llamadas correctas, fallidas y con monitorización
  desactivada, sin alterar el resultado ni ocultar la excepción.
- JDBC: al borrar una mascota o su tipo se borran las visitas dependientes,
  sin eliminar al propietario; se comprueba la conservación del tipo cuando
  se borra solo la mascota.

**Fiabilidad de compilación:** en el workspace se observaron errores
intermitentes de archivos MapStruct ausentes y clases de Java con errores de
compilación. Estaba activo el servidor Java de VS Code; `javap` mostró una
clase con errores de compilación generada fuera del flujo normal de `javac`.
Una posible interferencia con Maven sobre `target` explica el síntoma, aunque
no se ha confirmado toda la cadena causal. Las ejecuciones aisladas anteriores
terminaron correctamente. Revisar esta interacción antes de automatizar el
build en el mismo directorio; no ejecutar builds simultáneos sobre `target`.

En cada copia aislada se usó:

```powershell
.\mvnw.cmd test jacoco:report "-Djacoco.destFile=target\jacoco-isolated.exec" "-Djacoco.dataFile=target\jacoco-isolated.exec" "-Djacoco.append=false"
```

La selección unitaria se ejecutó con:

```powershell
.\mvnw.cmd test jacoco:report "-Dtest=*UnitTests,PetclinicMapperTests,OwnerBehaviorTests,PetBehaviorTests,BindingErrorsResponseTests,ExceptionControllerAdviceTests,CallMonitoringAspectTests" "-Djacoco.destFile=target\jacoco-unit-only.exec" "-Djacoco.dataFile=target\jacoco-unit-only.exec" "-Djacoco.append=false"
```

### Resultado final de la fase 3 e interpretación del 90 %

Tras el análisis de mutantes de la fase 10 se añadieron 15 pruebas unitarias
más (`VetRestControllerUnitTests`, `ClinicServiceDelegationUnitTests`) y se
reforzaron cuatro pruebas existentes. Medición en copia aislada con
`mvnw clean verify`:

| Medida | Baseline: suite original | Final: suite completa |
|---|---:|---:|
| Tests | 27 | 139 |
| Líneas JaCoCo | 358/1.448 = 24,72 % | 1.318/1.448 = **91,02 %** |
| Ramas JaCoCo | 48/346 = 13,87 % | 284/346 = **82,08 %** |
| Solo pruebas unitarias (97 tests) | — | 815/1.448 = 56,28 % líneas; 218/346 = 63,01 % ramas |

Evidencias: [suite completa final](evidencias/fase3-backend-jacoco-final.xml) y
[selección unitaria final](evidencias/fase3-backend-jacoco-solo-unitarias-final.xml).

**SonarQube antes y después (backend):**

| Métrica (Overall Code) | Antes ([captura](evidencias/fase1-backend-summary-overall.png)) | Después ([captura](evidencias/fase3-sonar-backend-overall-despues.png)) |
|---|---:|---:|
| Quality Gate | Passed | Passed |
| Coverage | 27,0 % | **90,1 %** |
| Duplicated Lines | 0,0 % | 0,0 % |
| Security | 18 issues (D) | 18 issues (D) |
| Reliability | 9 issues (D) | 9 issues (D) |
| Maintainability | 14 issues (A) | 14 issues (A) |

New Code después ([captura](evidencias/fase3-sonar-backend-new-code-despues.png)):
0 issues nuevos y 0,0 % de duplicación sobre 2,2k líneas nuevas. La cobertura de
New Code aparece como «not enough lines to compute coverage» porque las líneas
nuevas son sobre todo de test, que no cuentan como código a cubrir. Los issues
de seguridad y fiabilidad no cambian: la fase añadió pruebas, no corrigió
código de producción. Informe JaCoCo publicado en Jenkins:
[captura del build #2](evidencias/fase3-jenkins-jacoco-build2.png).

**Qué exige el enunciado.** La fase 3 dice textualmente que hay que añadir
pruebas unitarias nuevas con JUnit 5 y Mockito y que «s'ha d'arribar a una
cobertura del 90 %», y propone medirla con `mvn clean verify` y
`mvn jacoco:report`, comandos que ejecutan **toda** la suite. El enunciado no
pide expresamente que el 90 % proceda solo de pruebas unitarias. Por ello se
toma como cifra oficial la cobertura JaCoCo de `mvn clean verify` (91,02 %), y
se informa por transparencia de la cifra obtenida solo con unitarias. Si el
profesor exigiera el 90 % exclusivamente unitario, ese requisito **no** se
cumpliría todavía: la diferencia se concentra en repositorios JDBC/JPA, que se
validan mejor con pruebas de integración contra base de datos que con mocks.

Para que el objetivo no dependa de una revisión manual, se elevó la regla
`jacoco:check` del `pom.xml` de 20 %/10 % a **90 % de líneas y 80 % de
ramas**: `mvn verify` y, por tanto, Jenkins fallan si la cobertura baja.

**Pruebas añadidas en este lote:**

- `VetRestControllerUnitTests` (11): lista vacía → 404; lista con datos → 200;
  veterinario inexistente → 404 sin mapear; alta sin especialidades con
  `Location`; alta y actualización que sustituyen las especialidades por las
  guardadas (riesgo: duplicar especialidades sin ID); actualización que copia
  nombres y elimina especialidades anteriores; actualización/borrado de un ID
  inexistente sin escrituras; borrado correcto → 204.
- `ClinicServiceDelegationUnitTests` (4): cada operación del servicio usa el
  repositorio correcto y devuelve exactamente su resultado; entidades
  ausentes → `null` (riesgo: confundir repositorios o perder resultados).

## Fase 4: pipeline Jenkins

El [`Jenkinsfile`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/Jenkinsfile) del backend incluye
todas las etapas mínimas del enunciado:

| Etapa | Qué hace | Criterio de fallo |
|---|---|---|
| Checkout | `checkout scm` del repositorio configurado en el job | Error de Git |
| Build, unit tests y JaCoCo | `mvnw clean verify`; publica JUnit | Test fallido o JaCoCo < 90 % líneas / 80 % ramas |
| SonarQube analysis | Scanner Maven con `withSonarQubeEnv('SonarQube-local')` | Error de análisis |
| Quality Gate | `waitForQualityGate abortPipeline: true` con secreto de webhook | Gate distinto de OK → **pipeline FAILED** |
| Mutation testing (PIT) | `pitest-maven:mutationCoverage` | Mutation score < 70 % |
| Arrancar backend | JAR generado + health check `/petclinic/actuator/health` | Sin HTTP 200 en 180 s o proceso terminado |
| Instalar herramientas de test | `npm ci` en `tests/` (Newman, htmlextra, Playwright) | Error de instalación |
| API tests (Newman) | Colección + environment, informes `cli,htmlextra,junit` | Aserción fallida |
| Arrancar frontend | Clona el frontend, `npm ci` con Node 18, `ng serve` + health check | Sin HTTP 200 en 300 s |
| Smoke E2E (Playwright) | 2 pruebas en Chromium headless | Prueba fallida |
| Impact analysis IA | Agente headless (opcional, parámetro `RUN_AI_ANALYSIS`) | Error del agente o informe vacío |
| `post { always }` | Para backend/frontend, publica JUnit, archiva y publica HTML (JaCoCo, PIT, Newman, Playwright) | — |

El gate es bloqueante: tras `waitForQualityGate` con `abortPipeline: true`
no se ejecuta ninguna etapa posterior. Esto ya se demostró con el job
experimental (ver antecedentes). El pipeline tiene `githubPush()` para la
fase 8 y `disableConcurrentBuilds()` porque usa puertos fijos (9966 y 4200).
El frontend se clona desde el fork del alumno
`https://github.com/JoanValdezIMP/spring-petclinic-angular` (rama `master`,
idéntica al baseline); el webhook obligatorio se configura sobre el repositorio
que contiene el `Jenkinsfile` (backend).

**Diferencias Windows/Linux:** el agente es Windows, por lo que se usa `bat`
y `powershell` (`mvnw.cmd`, `taskkill`). En Linux serían `sh`, `./mvnw` y
`kill`; los scripts de `ci/` tendrían su equivalente con `curl` en bucle.

**Antecedentes verificados (job experimental local):** Jenkins 2.580.2 dispone del plugin SonarQube Scanner 2.19.1, instalado y cargado correctamente. El servidor `SonarQube-local` apunta a `http://localhost:9000` y tiene una credencial configurada y probada mediante un análisis Jenkins. Desde el contenedor SonarQube, el endpoint `http://host.docker.internal:8080/sonarqube-webhook/` responde HTTP 405 a GET: hay conectividad. Se creó un webhook con secreto y se permitió solo la IP privada `192.168.65.254` en SonarQube, manteniendo activa la validación. El job experimental local `petclinic-qe-local-check` #1 compiló una copia aislada, ejecutó 124 tests sin fallos y generó JaCoCo con 90,54 % de líneas y 80,92 % de ramas ([XML](evidencias/fase4-jenkins-jacoco.xml)). El análisis SonarQube terminó correctamente con Quality Gate `OK`; Jenkins esperaba la tarea `IN_PROGRESS` y recibió el webhook configurado con secreto, cuya entrega consta como HTTP 200. SonarQube calculó 89,2 % de cobertura global con su métrica propia; no es la misma cifra que JaCoCo de líneas. El job local no hace checkout de GitHub. Para verificar el bloqueo, se asoció temporalmente solo al backend un gate separado con cobertura global mínima del 100 %: el job #2 pasó 124 tests, pero el gate devolvió `ERROR` con 89,2 % de cobertura Sonar, Jenkins terminó `FAILURE` y la etapa posterior de prueba quedó omitida. Se restauró el gate original y se verificó la asociación de ambos proyectos mediante la API. El job #3 pasó los 124 tests, obtuvo gate `OK`, ejecutó la etapa testigo y terminó `SUCCESS`. El gate temporal queda sin proyectos asignados. Faltan probar el Jenkinsfile desde SCM y completar las etapas posteriores.

**Ejecución desde SCM verificada:** job `petclinic-qe-pipeline` (*Pipeline
script from SCM*, fork `main`), build **#2**, revisión `a33349b`, resultado
**SUCCESS** en 6 min 16 s. En el log constan: 139 tests correctos, análisis
SonarQube y Quality Gate OK, PIT 446/495 (90 %), backend disponible (HTTP 200
en `/actuator/health`), Newman 18 peticiones / 45 aserciones sin fallos,
frontend disponible (HTTP 200), Playwright 2 pruebas correctas, etapa IA
omitida por su condición (`RUN_AI_ANALYSIS=false`) y parada de ambos servicios
en `post`. Jenkins publica los informes HTML JaCoCo, PIT, Newman y Playwright y
archiva `target/`, `tests/reports` y `ci-logs`. El build #1 se colgó (ver
fase 5). Build #2 con las revisiones de ambos repositorios: [captura](evidencias/fase4-jenkins-build2-repos.png). Vista de etapas de los builds #2 a #11 ([captura](evidencias/fase4-jenkins-stages.png)): todos pasan las etapas de build, tests, SonarQube, Quality Gate, PIT, backend, Newman, frontend y Playwright. La etapa de IA aparece como omitida (») cuando `RUN_AI_ANALYSIS=false`, y en rojo en #5, #7 y #8 por los fallos descritos en la fase 9.

## Fase 5: arranque automático del backend

Estrategia elegida (ADR-002): **arrancar el JAR** que genera `mvn verify`,
sin volver a compilar. [`ci/start-service.ps1`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/ci/start-service.ps1)
lanza el proceso en segundo plano, guarda su PID y consulta la URL de salud
cada 2 s hasta recibir HTTP 200, con un límite de tiempo; falla antes si el
proceso termina. No hay `sleep` fijo como mecanismo de espera: la pausa de 2 s
es solo el intervalo entre consultas. [`ci/stop-service.ps1`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/ci/stop-service.ps1)
detiene el árbol de procesos en `post { always }`, también si el build falla.

**Incidencia en Jenkins (build #1 del job desde SCM):** las etapas hasta PIT
pasaron (139 tests, gate OK) y el backend respondió HTTP 200 en 10 s, pero el
paso «Arrancar backend» no terminó nunca. Causa: en Jenkins para Windows, un
proceso lanzado con `Start-Process` hereda los handles de salida del paso y
Jenkins espera a que se cierren. Solución (commit `a33349b`): crear el proceso
con WMI (`Win32_Process.Create`), que no hereda handles ni las variables del
paso; por eso el comando incluye rutas absolutas y el `PATH` de Node 18.
Verificado en local: arranque, HTTP 200 y parada del árbol de procesos.

Verificación local (20/12/2026): con el JAR de la copia aislada, el script
informó `backend disponible: HTTP 200 en http://127.0.0.1:9966/petclinic/actuator/health`.
El backend usa H2 en memoria: cada arranque parte de datos limpios, lo que hace
repetibles Newman y Playwright.

## Fase 6: Postman y Newman

 la colección
[`petclinic.postman_collection.json`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/tests/api/petclinic.postman_collection.json)
realiza CRUD de propietarios, tipos de mascota y especialidades: extrae cada
ID, comprueba los datos antes y después de actualizarlos y verifica el 404 tras
borrar. Newman 6.2.3 con htmlextra 1.23.1 ejecutó 18 peticiones y 45
aserciones sin fallos (exit 0); [informe HTML](evidencias/fase6-newman-local.html).
Se usó un backend aislado con H2. El límite de 3 segundos por respuesta es una
tolerancia funcional para CI local (máximo observado 36 ms en esa ejecución),
no un compromiso de rendimiento. Las peticiones crean y borran datos: ejecutar
solo contra una base de pruebas aislada. Desde la fase 4 la colección se ejecuta en Jenkins (etapa «Newman»).
Un primer intento con teléfono de nueve dígitos devolvió HTTP 500: la entidad
exige diez, aunque OpenAPI admite entre 1 y 20. Es una discrepancia observada
pendiente de investigación; se corrigieron los datos del test, no producción.
Con el backend de pruebas ya arrancado y Newman/htmlextra instalados, desde
la raíz del backend se puede reproducir con:

```powershell
newman run tests\api\petclinic.postman_collection.json -r cli,htmlextra --reporter-htmlextra-export target\newman-report.html --timeout-request 10000
```
Se añadió el environment exportable
[`jenkins.postman_environment.json`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/tests/api/jenkins.postman_environment.json),
que solo contiene `baseUrl` (sin secretos: la seguridad del backend está
desactivada en este perfil). Las versiones de Newman y htmlextra quedan
fijadas en [`tests/package.json`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/tests/package.json)
y `package-lock.json`, para que Jenkins no dependa de instalaciones globales.
Segunda ejecución local con el JAR arrancado por `start-service.ps1`: 18
peticiones y 45 aserciones correctas, respuesta media 45 ms y máxima 336 ms
([informe](evidencias/fase6-newman-local-2.html)). El criterio de 3 s deja
margen frente a la primera petición en frío sin ocultar un bloqueo real.
Informe htmlextra publicado en Jenkins (build #2, 18 peticiones, 45 aserciones, 0 fallos): [captura](evidencias/fase6-jenkins-newman-build2.png).

## Fase 7: smoke E2E con Playwright

[`tests/e2e/smoke.spec.ts`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/tests/e2e/smoke.spec.ts)
contiene dos pruebas cortas con Playwright 1.65.2 (Chromium headless):

1. **La página principal carga:** abre la raíz y espera el título
   «Welcome to Petclinic». Riesgo: el frontend no compila o no se sirve.
2. **Integración frontend-backend:** navega por el menú *Owners → Search*,
   espera la petición `GET /petclinic/api/owners` con HTTP 200 y comprueba que
   aparece «George Franklin» (dato inicial de H2). Riesgo: URL del API, CORS o
   backend caído.

La app tiene `<base href="/petclinic">`; con `ng serve` se sirve en la raíz y
las rutas profundas devuelven 404, por eso la prueba navega como un usuario.
Un primer intento con `--serve-path /petclinic/` dejó la app en «Loading...»
porque los scripts no se resolvían; se descartó. Playwright exige Node ≥ 20 y
Angular 16 exige Node 18: el pipeline usa Node 18 solo para el frontend.

Resultado local: **2 pruebas correctas** (2,6 s).
[Informe HTML](evidencias/fase7-playwright-local/index.html) y
[JUnit](evidencias/fase7-playwright-junit.xml).

**En Jenkins (build #11):** las 2 pruebas pasan dentro del pipeline (555 ms y 696 ms). Ver la [captura](evidencias/fase7-playwright-jenkins-build11.png) y el [informe HTML archivado](evidencias/fase7-playwright-jenkins-build11/index.html). Incidencia: dentro de Jenkins, el informe publicado se ve en negro, porque la política de seguridad de contenido (CSP) de Jenkins bloquea el JavaScript de los informes publicados con HTML Publisher, y el informe de Playwright es una aplicación JavaScript. No se relajó la CSP, porque eso debilitaría la seguridad de Jenkins. El informe se consulta descargando el zip del build o abriendo la copia archivada, y en Jenkins se ve el resultado JUnit en «Tests».

## Fase 8: webhook de GitHub

Jenkins corre en `localhost:8080`; GitHub no puede alcanzarlo directamente.
Se expone temporalmente con **ngrok 3.39.11** y el dominio estático gratuito
`https://catcher-scope-anyway.ngrok-free.dev` (configurado también como URL de
Jenkins):

```powershell
ngrok http --url=catcher-scope-anyway.ngrok-free.dev 8080
```

Webhook en el fork del backend: Payload URL
`https://catcher-scope-anyway.ngrok-free.dev/github-webhook/`,
`application/json`, evento *push*. El job `petclinic-qe-pipeline` tiene el
trigger «GitHub hook trigger for GITScm polling» (`githubPush()` en el
`Jenkinsfile`). Se desactivó el job antiguo `petclinic-ci`, que escuchaba el
mismo repositorio, para que un push no lance dos builds.

**Verificación:** tras editar el `README` del fork en GitHub, Jenkins inició
automáticamente el build **#3** con la causa «Started by GitHub push by
JoanValdezIMP». Lo mismo ocurrió con los builds #4, #6 y #10. En la [captura del build #10](evidencias/fase8-jenkins-build10-push.png) se ven la causa «Started by GitHub push by JoanValdezIMP», el commit f95a061 que lo lanzó, las revisiones de los dos repositorios y los tests sin fallos. *Delivery* del webhook correspondiente, del 22/12 a las 19:46:50, evento `push`, **respuesta 200** en 1,2 s ([captura](evidencias/fase8-webhook-delivery-200.png)). La lista muestra también el `ping` inicial y los *push* del 20/12, todos correctos.

El túnel solo existe mientras ngrok está en ejecución y expone Jenkins (con
login) a internet: se cierra al terminar. Mejora posible: que un push al fork
del frontend también lance la validación integrada.

## Fase 9: impact analysis con IA en modo headless

Integrado en el pipeline; primera ejecución en el build #5 (ver abajo). [`ci/ai-impact-analysis.ps1`](https://github.com/JoanValdezIMP/petclinic-rest-practice/blob/main/ci/ai-impact-analysis.ps1)
construye un prompt con: rango de commits desde el último build correcto, lista
de ficheros cambiados, diff (limitado a 60.000 caracteres y sin JSON ni
`docs/`), inventario de tests y cifras de JaCoCo, PIT, Newman y Playwright.
Pide responder las seis preguntas del enunciado (funcionalidades afectadas,
riesgo de regresión, tests a reejecutar, tests nuevos con prioridad y
seguridad) más la interpretación de los resultados, y guarda
`reports/ai/ai-impact-analysis.md` como artefacto.

Agente elegido: **Gemini CLI 0.72.1**, invocado en modo headless con
`gemini -p ... --approval-mode plan --output-format text`: recibe el contexto
por la entrada estándar y el modo `plan` es de solo lectura (no edita ficheros
ni ejecuta comandos). El alumno autorizó explícitamente enviar el diff del
backend a Google para esta fase. El script fuerza UTF-8 porque PowerShell 5.1
envía ASCII a los procesos nativos y perdería las tildes. La clave se
inyecta desde la credencial Jenkins `ai-agent-api-key` y no se imprime. La etapa
está **desactivada por defecto** (`RUN_AI_ANALYSIS=false`) porque envía código
a un proveedor externo: debe activarla conscientemente el alumno.

**Primera ejecución (build #5):** todas las etapas anteriores pasaron y se
generó y archivó `prompt.md`, pero Gemini CLI terminó con código 55: en modo
headless se niega a trabajar en carpetas no marcadas como de confianza y,
además, sustituye el modo `plan` por `default`. Solución (commit `da024f4`):
`GEMINI_CLI_TRUST_WORKSPACE=true` solo para el workspace del pipeline, y
salida de errores del agente a `reports/ai/agent-stderr.log`, porque en
PowerShell 5.1 una línea en stderr de un proceso nativo se trata como error.

**Segunda ejecución (build #7, 22/12):** todas las etapas previas pasaron, incluido el Quality Gate (**OK**, ya con la condición de Security Rating global). Gemini CLI arrancó y se autenticó con la clave, pero la API respondió «prepayment credits are depleted»: el proyecto de Google al que pertenece la clave no tiene saldo. El fallo es de cuenta, no del pipeline; el `agent-stderr.log` archivado permitió diagnosticarlo sin exponer la clave.

**Build #8:** con una clave nueva de un proyecto sin facturación (nivel gratuito) la API devolvió HTTP 429: Gemini CLI hace varias llamadas por análisis y superó el límite de 5 peticiones por minuto del nivel gratuito.

**Build #9 (22/12): SUCCESS con la etapa IA.** Quality Gate OK, Newman y Playwright correctos y [informe de Gemini](evidencias/fase9-ia-build9/ai-impact-analysis.md) generado y archivado ([prompt enviado](evidencias/fase9-ia-build9/prompt.md)).

**Valoración crítica del informe (revisión humana):**

- **Responde a las seis preguntas** del enunciado con el formato pedido: funcionalidades afectadas, tabla de riesgo por componente, tests a reejecutar (con nombres reales del inventario), tests nuevos con prioridad P1-P3 y seguridad, más la interpretación de los resultados.
- **Rango vacío:** el build #6 ya había compilado el mismo commit (`da024f4`), así que el diff estaba vacío. El agente lo reconoció y no inventó cambios, pero basó el análisis solo en métricas y mutantes. Es una limitación del diseño: el análisis aporta más cuando el push contiene cambios.
- **Imprecisión:** habla de «48 mutantes supervivientes». En realidad 48 es el total de mutantes **no eliminados** (supervivientes más sin cobertura), porque el prompt solo daba eliminados/total. Mejora: dar los dos valores por separado.
- **Aciertos útiles:** señala, igual que nuestro análisis manual de la fase 10, el `addAllErrors` superviviente de `ExceptionControllerAdvice` y los *setters* de los mapeadores. Además, prioriza `User.getEnabled` como riesgo de seguridad (un usuario deshabilitado que pudiera autenticarse), un caso que no se había analizado a mano.
- **Afirmaciones débiles:** que usar Java 21 y Spring Boot 3.5 implique estar protegido frente a vulnerabilidades conocidas no está demostrado: haría falta un análisis de dependencias (p. ej. OWASP Dependency-Check). Y «18 tests de API son insuficientes» es una opinión sin criterio de riesgo.

**Build #11 (22/12): análisis de todos los cambios de la práctica.** Para que el agente analizara un cambio real, se añadió el parámetro `AI_BASE_REF` (commit `f95a061`). También se separaron en el prompt los mutantes supervivientes (17) y los sin cobertura (31). El build se lanzó con `AI_BASE_REF=3517691`, el proyecto original del profesor: 31 ficheros y unos 116.000 caracteres de diff, enviados completos. Resultado: SUCCESS, Quality Gate OK, [informe](evidencias/fase9-ia-build11/ai-impact-analysis.md) y [prompt](evidencias/fase9-ia-build11/prompt.md).

Valoración del segundo informe:

- **Resume bien el cambio:** pipeline con SonarQube, PIT, JaCoCo y *health checks*; suite de tests unitarios; Newman y Playwright; umbrales 90 %/80 % y 70 % de PIT.
- **Riesgos que no estaban en el primer informe:** el script `start-service.ps1` con WMI puede dejar procesos huérfanos si se cancela el pipeline. Es un riesgo real: `stop-service.ps1` se ejecuta en `post`, pero un corte del agente de Jenkins lo evitaría. También destaca la coexistencia de `BasicAuthenticationConfig` y `DisableSecurityConfig` (seguridad desactivada por perfil) y el envío del diff a un proveedor externo, que exige autorización explícita (aquí la dio el alumno).
- **Tests nuevos razonables** y priorizados: validación negativa de mapeos (P1), integración con una base de datos real (P1), autorización por roles E2E (P2) y *contract testing* frontend-backend (P3).
- **Imprecisiones:** propone probar «perfiles distintos a HSQLDB», aunque el pipeline usa H2 (el `pom.xml` incluye ambas bases). Repite como urgentes mutantes de los mapeadores que ya se analizaron en la fase 10, donde se mejoraron las aserciones de `PetclinicMapperTests`; los que quedan están en métodos auxiliares generados.

Comparando #9 y #11: el valor del agente depende del contexto que recibe. Con un diff vacío solo reinterpreta métricas; con el diff real propone riesgos concretos del cambio.

Conclusión: el agente sirve como apoyo para priorizar, no como fuente de verdad; cada recomendación debe contrastarse con el código y los informes.

## Fase 10: mutation testing con PIT

Herramienta (ADR-005): **PIT 1.31.0** con `pitest-junit5-plugin` 1.2.3,
configurado en el `pom.xml`. Se ejecuta **solo con las pruebas unitarias**
(`*UnitTests` y las clases unitarias de mapeadores, modelo, errores y
monitorización) sobre las clases que estas cubren: controladores, *advice*,
servicios, mapeadores, modelo y utilidades. Los repositorios se excluyen
porque se validan con pruebas de integración. Umbral de fallo: 70 %.

```powershell
.\mvnw.cmd test-compile org.pitest:pitest-maven:mutationCoverage
```

| Medida | Inicial | Final |
|---|---:|---:|
| Mutantes generados | 495 | 495 |
| Eliminados | 369 | 446 |
| Supervivientes | 36 | 18 |
| Sin cobertura | 90 | 31 |
| **Mutation score** | **75 %** | **90 %** |
| Test strength (eliminados / cubiertos) | 91 % | 96 % |
| Cobertura de líneas de las clases mutadas | 83 % | 92 % |

Informes: [inicial](evidencias/fase10-pit-inicial/index.html) y
[final](evidencias/fase10-pit-final/index.html). El mismo resultado se publica en Jenkins (build #2: 446/495 = 90 %, cobertura de líneas 92 %, *test strength* 96 %): [captura](evidencias/fase10-jenkins-pit-build2.png).

**Análisis de mutantes supervivientes:**

| # | Mutante | Diagnóstico | Acción |
|---|---|---|---|
| 1 | `VisitRestController.updateVisit:93`, eliminada `setDate` | La prueba usaba la fecha 20/12/2026, que coincide con *hoy*, el valor por defecto de `Visit`. La aserción pasaba por casualidad: carencia real. | Fecha pasada (2019-03-04). **Eliminado.** |
| 2 | `Owner.getPets:94`, eliminada la ordenación | Con solo dos mascotas, el orden del `HashSet` podía coincidir con el alfabético. | Seis mascotas en orden inverso y comparación de la lista completa. **Eliminado.** |
| 3 | `OwnerMapperImpl.toOwner:52-55` y similares, eliminados `setFirstName`, `setAddress`, `setCity`… | Las pruebas de mapeo solo comprobaban algunos campos: un campo perdido no se detectaba. | Aserciones de todos los campos en ambos sentidos y en los DTO de creación. **Eliminados.** |
| 4 | `ClinicServiceImpl.findPetById:192`, devuelve `null` | Solo se probaba el caso de mascota inexistente. | Prueba de delegación que exige la misma instancia. **Eliminado.** |
| 5 | `ExceptionControllerAdvice:107`, eliminada `addAllErrors` | **Mutante equivalente** que revela un defecto de diseño: los errores de validación se calculan en `BindingErrorsResponse` pero no se incluyen en la respuesta, así que eliminarlos no cambia nada observable. | Se documenta; no se modifica producción en esta práctica. |
| 6 | `Vet.getSpecialties:58`, eliminada la ordenación | Ninguna prueba unitaria usa varias especialidades desordenadas. | Pendiente, mismo patrón que el n.º 2. |

Los 31 mutantes sin cobertura restantes están sobre todo en código generado por
MapStruct para nulos y en `UserRestController`/`RootRestController`, que solo
se ejecutan en pruebas de integración.

## Conclusiones, problemas encontrados y mejoras

### Conclusiones

- **Pipeline completo y bloqueante.** Un *push* al fork del backend lanza Jenkins vía webhook y ngrok. El pipeline compila y pasa 139 tests con JaCoCo ≥ 90 % de líneas y ≥ 80 % de ramas, analiza con SonarQube y se detiene si el Quality Gate falla. Después ejecuta PIT (≥ 70 %), arranca el backend con *health check*, lanza Newman, arranca el frontend y ejecuta el smoke E2E. Se han cubierto tres niveles de prueba (unitario, API y E2E), y cada uno puede detener el build.
- **Cobertura:** del 27,0 % al 90,1 % en SonarQube (JaCoCo: de 24,72 % a 91,02 % de líneas). Lo relevante no es la cifra: PIT demostró que con un 75 % de mutantes eliminados muchas líneas «cubiertas» no se verificaban. Tras reforzar las aserciones se llegó al 90 %.
- **Quality Gate con criterio:** New Code exigente (0 issues nuevos, 80 % de cobertura, ≤ 3 % de duplicación) y Overall Code como suelo que impide empeorar (cobertura ≥ 25 %, duplicación ≤ 3 %, Security Rating no peor que D). El backend mantiene 18 issues de seguridad heredados: el gate impide empeorar, pero no los corrige.
- **IA como apoyo, no como oráculo:** el agente headless resultó útil cuando recibió el diff real (build #11). Detectó riesgos que no se habían analizado, como los procesos huérfanos o la seguridad desactivable por perfil, pero también repitió problemas ya resueltos. Sus recomendaciones se revisaron a mano.

### Problemas encontrados y cómo se resolvieron

| Problema | Causa | Solución |
|---|---|---|
| El build #1 se quedaba colgado al arrancar el backend | En Windows, `Start-Process` hereda los *handles* del paso de Jenkins, que espera a que se cierren | Crear el proceso con WMI (`Win32_Process.Create`) |
| El frontend se quedaba en «Loading...» | `--serve-path /petclinic/` y `<base href="/petclinic">` sin barra final | Servir en la raíz y navegar por el menú |
| Versiones de Node incompatibles | Angular 16 necesita Node 18; Playwright 1.65, Node ≥ 20 | Node 18 portátil solo para el frontend |
| HTTP 500 en Newman con un teléfono de 9 dígitos | La entidad exige 10 dígitos; OpenAPI admite de 1 a 20 | Se corrigieron los datos del test; la discrepancia queda documentada |
| Gemini CLI terminaba con el código 55 (#5) | En modo headless exige que la carpeta sea de confianza | `GEMINI_CLI_TRUST_WORKSPACE` solo en el workspace |
| Fallos de la IA por cuota (#7 y #8) | Saldo prepagado agotado; límite de 5 peticiones/min del nivel gratuito | Clave de un proyecto sin facturación y reintento |
| Diff vacío en el análisis IA (#9) | Se relanzó el mismo commit | Parámetro `AI_BASE_REF` |
| Informe de Playwright en negro dentro de Jenkins | La CSP de Jenkins bloquea su JavaScript | Consultar el zip o la copia archivada; se ve el JUnit en «Tests» |
| SonarQube caído tras reiniciar | Docker Desktop no arranca solo | Arrancar Docker y el contenedor antes del pipeline |

### Posibles mejoras

1. **Seguridad:** corregir y revisar los 18 issues de seguridad (CORS, CSRF, consultas dinámicas…) y subir la condición global a Security Rating A. Añadir un análisis de dependencias (OWASP Dependency-Check).
2. **Pruebas de integración de repositorios** contra una base de datos real (Testcontainers), que es donde se concentra la diferencia entre cobertura unitaria (56 %) y total (91 %).
3. **Validación cruzada:** que un *push* al frontend también lance la validación integrada, con un webhook y un job en el repositorio Angular.
4. **Mutantes pendientes:** `Vet.getSpecialties` (ordenación) y `User.getEnabled`, señalado por la IA, con pruebas específicas.
5. **Portabilidad:** contenerizar backend y frontend (Docker Compose) para no depender de Windows, WMI ni del Node portátil, y ejecutar Jenkins en Linux.
6. **Exposición de Jenkins:** sustituir ngrok por un servidor accesible o por GitHub Actions con un *runner* propio. Ahora el túnel expone Jenkins (con login) mientras está abierto.

## Estado del workspace y Git

Angular añadió una configuración de analíticas a `angular.json` y los
escáneres generaron `.sonar` y `.scannerwork`; el `.gitignore` del backend
ignora ahora `.sonar/`, `.scannerwork/`, `ci-logs/`, `reports/` y `frontend/`.
Los cambios del backend están publicados en el fork (último commit `f95a061`). El
frontend no tiene cambios que publicar: solo el `angular.json` local y
`.scannerwork`, que no se suben.
