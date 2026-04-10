# Diagrama de clases por capas (PlantUML)

Este diagrama representa la arquitectura completa del proyecto en capas: controller, dto, service, repository y model.

```plantuml
@startuml
skinparam classAttributeIconSize 0

package "controller" {
  class AdministrativoController
  class EstudianteController
  class ProfesorController
  class ApiExceptionHandler
}

package "dto" {
  class ApiResponseDto
  class AdministrativoLoginRequestDto
  class AdministrativoNotificacionRequestDto
  class AprobacionRequestDto
  class EstudianteLoginRequestDto
  class EstudianteNotificacionRequestDto
  class ProfesorLoginRequestDto
  class ProfesorNotificacionRequestDto
  class EvaluacionRequestDto
}

package "service" {
  class AdministrativoService
  class EstudianteService
  class ProfesorService
  class CorreoService
}

package "repository" {
  interface AdministrativoOperacionRepository
  interface EstudianteOperacionRepository
  interface ProfesorOperacionRepository
  interface CorreoRegistroRepository

  class PostgresAdministrativoOperacionRepository
  class PostgresEstudianteOperacionRepository
  class PostgresProfesorOperacionRepository
  class PostgresCorreoRegistroRepository
  class DatabaseSchemaInitializer
}

package "model" {
  interface Aprobador
  interface Notificable
  interface Autenticable
  interface Evaluador

  abstract class Persona
  class Administrativo
  class Estudiante
  class Profesor
}

AdministrativoController --> AdministrativoService
EstudianteController --> EstudianteService
ProfesorController --> ProfesorService
ApiExceptionHandler ..> ApiResponseDto

AdministrativoController ..> AdministrativoLoginRequestDto
AdministrativoController ..> AdministrativoNotificacionRequestDto
AdministrativoController ..> AprobacionRequestDto
EstudianteController ..> EstudianteLoginRequestDto
EstudianteController ..> EstudianteNotificacionRequestDto
ProfesorController ..> ProfesorLoginRequestDto
ProfesorController ..> ProfesorNotificacionRequestDto
ProfesorController ..> EvaluacionRequestDto

AdministrativoService ..> ApiResponseDto
EstudianteService ..> ApiResponseDto
ProfesorService ..> ApiResponseDto

AdministrativoService --> AdministrativoOperacionRepository
AdministrativoService --> CorreoService
EstudianteService --> EstudianteOperacionRepository
EstudianteService --> CorreoService
ProfesorService --> ProfesorOperacionRepository
ProfesorService --> CorreoService
CorreoService --> CorreoRegistroRepository

PostgresAdministrativoOperacionRepository ..|> AdministrativoOperacionRepository
PostgresEstudianteOperacionRepository ..|> EstudianteOperacionRepository
PostgresProfesorOperacionRepository ..|> ProfesorOperacionRepository
PostgresCorreoRegistroRepository ..|> CorreoRegistroRepository

DatabaseSchemaInitializer ..> PostgresAdministrativoOperacionRepository
DatabaseSchemaInitializer ..> PostgresEstudianteOperacionRepository
DatabaseSchemaInitializer ..> PostgresProfesorOperacionRepository
DatabaseSchemaInitializer ..> PostgresCorreoRegistroRepository

AdministrativoService ..> Administrativo
EstudianteService ..> Estudiante
ProfesorService ..> Profesor
ProfesorService ..> Estudiante

Administrativo --|> Persona
Estudiante --|> Persona
Profesor --|> Persona

Administrativo ..|> Aprobador
Administrativo ..|> Notificable
Administrativo ..|> Autenticable
Estudiante ..|> Notificable
Estudiante ..|> Autenticable
Profesor ..|> Evaluador
Profesor ..|> Autenticable
Profesor ..|> Notificable
@enduml
```

## Lectura rápida

- La API entra por controller, viaja por service y persiste en repository.
- Los DTOs encapsulan los contratos de entrada/salida sin exponer el modelo interno.
- El modelo mantiene POO con herencia múltiple por interfaces (`Aprobador`, `Notificable`, `Autenticable`, `Evaluador`).
- `DatabaseSchemaInitializer` crea tablas al arranque si no existen.
