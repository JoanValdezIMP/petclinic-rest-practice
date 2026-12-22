Actua como Quality Engineer senior. Analiza los cambios del backend Spring PetClinic REST
(Java 21, Spring Boot 3.5, perfiles JDBC/JPA/Spring Data JPA, frontend Angular separado).
No inventes ficheros ni resultados: basate solo en el contexto. Si falta informacion, dilo.

Responde en espanol, en Markdown, con estas secciones:
1. Resumen del cambio.
2. Funcionalidades potencialmente afectadas.
3. Componentes con mas riesgo de regresion (tabla: componente, riesgo alto/medio/bajo, motivo).
4. Tests existentes que conviene volver a ejecutar (usa los nombres del inventario).
5. Tests nuevos recomendados (tabla: prueba, nivel unitario/API/E2E, prioridad P1-P3, riesgo cubierto).
6. Analisis de seguridad: riesgos observables en el diff y en la configuracion (autenticacion,
   validacion de entradas, CORS/CSRF, secretos, dependencias), indicando que es una revision
   estatica limitada y no una auditoria.
7. Interpretacion de los resultados del pipeline y mutantes supervivientes relevantes.

## Rango analizado
da024f4e5c0fcadb1443859bb0b44f450e3c4979..HEAD

## Ficheros cambiados


## Inventario de tests
SpringConfigTests, PetclinicMapperTests, OwnerBehaviorTests, PetBehaviorTests, ValidatorTests, ExceptionControllerAdviceTests, BindingErrorsResponseTests, OwnerRestControllerUnitTests, PetRestControllerUnitTests, PetTypeRestControllerUnitTests, SpecialtyRestControllerUnitTests, VetRestControllerTests, VetRestControllerUnitTests, VisitRestControllerUnitTests, ClinicServiceDelegationUnitTests, ClinicServiceUnitTests, UserServiceUnitTests, AbstractClinicServiceTests, ApplicationTestConfig, ClinicServiceJdbcTests, ClinicServiceJpaTests, ClinicServiceSpringDataJpaTests, CallMonitoringAspectTests

## Resultados del pipeline
JaCoCo BRANCH: 284/346
JaCoCo LINE: 1318/1448
PIT: 447/495 mutantes eliminados
  - org.springframework.samples.petclinic.mapper.PetMapperImpl.toPetType linea 129: removed call to org/springframework/samples/petclinic/model/PetType::setName
  - org.springframework.samples.petclinic.mapper.UserMapperImpl.roleDtoListToRoleSet linea 112: Replaced float division with multiplication
  - org.springframework.samples.petclinic.mapper.UserMapperImpl.roleDtoListToRoleSet linea 112: Replaced integer addition with subtraction
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVet linea 34: removed call to org/springframework/samples/petclinic/model/Vet::setLastName
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVet linea 48: removed call to org/springframework/samples/petclinic/model/Vet::setFirstName
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVet linea 49: removed call to org/springframework/samples/petclinic/model/Vet::setLastName
  - org.springframework.samples.petclinic.mapper.VetMapperImpl.toVetDto linea 64: removed call to org/springframework/samples/petclinic/rest/dto/VetDto::setLastName
  - org.springframework.samples.petclinic.mapper.VisitMapperImpl.toVisit linea 27: removed call to org/springframework/samples/petclinic/model/Visit::setId
  - org.springframework.samples.petclinic.mapper.VisitMapperImpl.toVisit linea 29: removed call to org/springframework/samples/petclinic/model/Visit::setDescription
  - org.springframework.samples.petclinic.rest.controller.BindingErrorsResponse.addAllErrors linea 76: removed call to org/springframework/samples/petclinic/rest/controller/BindingErrorsResponse$BindingError::setFieldValue
  - org.springframework.samples.petclinic.util.CallMonitoringAspect.invoke linea 89: Replaced long addition with subtraction
  - org.springframework.samples.petclinic.util.CallMonitoringAspect.invoke linea 86: removed call to org/springframework/util/StopWatch::stop
  - org.springframework.samples.petclinic.rest.advice.ExceptionControllerAdvice.handleMethodArgumentNotValidException linea 107: removed call to org/springframework/samples/petclinic/rest/controller/BindingErrorsResponse::addAllErrors
  - org.springframework.samples.petclinic.model.User.getEnabled linea 50: replaced Boolean return with False for org/springframework/samples/petclinic/model/User::getEnabled
  - org.springframework.samples.petclinic.model.User.getEnabled linea 50: replaced Boolean return with True for org/springframework/samples/petclinic/model/User::getEnabled
newman-junit.xml : tests=18 failures= errors=
playwright-junit.xml : tests=2 failures=0 errors=0

## Diff

