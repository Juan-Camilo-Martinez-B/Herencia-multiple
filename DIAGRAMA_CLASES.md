# Diagrama de clases por capas (PlantUML) - Completo

Este diagrama representa la arquitectura completa del proyecto en capas (`controller`, `dto`, `service`, `repository`, `model`) incluyendo atributos y métodos relevantes.  
En `model` se muestran explícitamente los getters y setters.

```plantuml
@startuml
skinparam classAttributeIconSize 0
hide empty members

package "controller" {
  class AdministrativoController {
    - administrativoService: AdministrativoService
    + AdministrativoController(administrativoService: AdministrativoService)
    + login(request: AdministrativoLoginRequestDto): ResponseEntity<ApiResponseDto>
    + aprobarSolicitud(request: AprobacionRequestDto): ResponseEntity<ApiResponseDto>
    + enviarNotificacion(request: AdministrativoNotificacionRequestDto): ResponseEntity<ApiResponseDto>
  }

  class EstudianteController {
    - estudianteService: EstudianteService
    + EstudianteController(estudianteService: EstudianteService)
    + login(request: EstudianteLoginRequestDto): ResponseEntity<ApiResponseDto>
    + enviarNotificacion(request: EstudianteNotificacionRequestDto): ResponseEntity<ApiResponseDto>
  }

  class ProfesorController {
    - profesorService: ProfesorService
    + ProfesorController(profesorService: ProfesorService)
    + login(request: ProfesorLoginRequestDto): ResponseEntity<ApiResponseDto>
    + enviarNotificacion(request: ProfesorNotificacionRequestDto): ResponseEntity<ApiResponseDto>
    + evaluar(request: EvaluacionRequestDto): ResponseEntity<ApiResponseDto>
  }

  class ApiExceptionHandler {
    + handleValidation(ex: IllegalArgumentException): ResponseEntity<ApiResponseDto>
    + handleInfra(ex: Exception): ResponseEntity<ApiResponseDto>
    - obtenerMensajeRaiz(throwable: Throwable): String
  }
}

package "dto" {
  class ApiResponseDto <<record>> {
    + operacion: String
    + mensaje: String
    + fecha: LocalDateTime
    + operacion(): String
    + mensaje(): String
    + fecha(): LocalDateTime
  }

  class AdministrativoLoginRequestDto <<record>> {
    + nombre: String
    + correo: String
    + area: String
    + usuario: String
    + password: String
    + nombre(): String
    + correo(): String
    + area(): String
    + usuario(): String
    + password(): String
  }

  class AdministrativoNotificacionRequestDto <<record>> {
    + nombre: String
    + correo: String
    + area: String
    + correoDestino: String
    + asunto: String
    + mensaje: String
    + nombre(): String
    + correo(): String
    + area(): String
    + correoDestino(): String
    + asunto(): String
    + mensaje(): String
  }

  class AprobacionRequestDto <<record>> {
    + nombre: String
    + correo: String
    + area: String
    + codigoSolicitud: String
    + correoDestino: String
    + nombre(): String
    + correo(): String
    + area(): String
    + codigoSolicitud(): String
    + correoDestino(): String
  }

  class EstudianteLoginRequestDto <<record>> {
    + nombre: String
    + correo: String
    + codigo: String
    + usuario: String
    + password: String
    + nombre(): String
    + correo(): String
    + codigo(): String
    + usuario(): String
    + password(): String
  }

  class EstudianteNotificacionRequestDto <<record>> {
    + nombre: String
    + correo: String
    + codigo: String
    + correoDestino: String
    + asunto: String
    + mensaje: String
    + nombre(): String
    + correo(): String
    + codigo(): String
    + correoDestino(): String
    + asunto(): String
    + mensaje(): String
  }

  class ProfesorLoginRequestDto <<record>> {
    + nombre: String
    + correo: String
    + especialidad: String
    + usuario: String
    + password: String
    + nombre(): String
    + correo(): String
    + especialidad(): String
    + usuario(): String
    + password(): String
  }

  class ProfesorNotificacionRequestDto <<record>> {
    + nombre: String
    + correo: String
    + especialidad: String
    + correoDestino: String
    + asunto: String
    + mensaje: String
    + nombre(): String
    + correo(): String
    + especialidad(): String
    + correoDestino(): String
    + asunto(): String
    + mensaje(): String
  }

  class EvaluacionRequestDto <<record>> {
    + profesorNombre: String
    + profesorCorreo: String
    + especialidad: String
    + estudianteNombre: String
    + estudianteCorreo: String
    + codigoEstudiante: String
    + nota: double
    + profesorNombre(): String
    + profesorCorreo(): String
    + especialidad(): String
    + estudianteNombre(): String
    + estudianteCorreo(): String
    + codigoEstudiante(): String
    + nota(): double
  }
}

package "service" {
  class AdministrativoService {
    - correoService: CorreoService
    - administrativoOperacionRepository: AdministrativoOperacionRepository
    + AdministrativoService(correoService: CorreoService, administrativoOperacionRepository: AdministrativoOperacionRepository)
    + login(request: AdministrativoLoginRequestDto): ApiResponseDto
    + aprobarSolicitud(request: AprobacionRequestDto): ApiResponseDto
    + enviarNotificacion(request: AdministrativoNotificacionRequestDto): ApiResponseDto
  }

  class EstudianteService {
    - correoService: CorreoService
    - estudianteOperacionRepository: EstudianteOperacionRepository
    + EstudianteService(correoService: CorreoService, estudianteOperacionRepository: EstudianteOperacionRepository)
    + login(request: EstudianteLoginRequestDto): ApiResponseDto
    + enviarNotificacion(request: EstudianteNotificacionRequestDto): ApiResponseDto
  }

  class ProfesorService {
    - correoService: CorreoService
    - profesorOperacionRepository: ProfesorOperacionRepository
    + ProfesorService(correoService: CorreoService, profesorOperacionRepository: ProfesorOperacionRepository)
    + login(request: ProfesorLoginRequestDto): ApiResponseDto
    + enviarNotificacion(request: ProfesorNotificacionRequestDto): ApiResponseDto
    + evaluar(request: EvaluacionRequestDto): ApiResponseDto
  }

  class CorreoService {
    - correoRegistroRepository: CorreoRegistroRepository
    - simulacionBloqueada: boolean
    + CorreoService(correoRegistroRepository: CorreoRegistroRepository, simulacionBloqueada: boolean)
    + enviarCorreo(destino: String, asunto: String, mensaje: String): void
  }
}

package "repository" {
  interface AdministrativoOperacionRepository {
    + guardarLogin(administrativo: Administrativo, usuario: String): void
    + guardarAprobacion(administrativo: Administrativo, codigoSolicitud: String, correoDestino: String): void
    + guardarNotificacion(administrativo: Administrativo, correoDestino: String, asunto: String, mensaje: String): void
  }

  interface EstudianteOperacionRepository {
    + guardarLogin(estudiante: Estudiante, usuario: String): void
    + guardarNotificacion(estudiante: Estudiante, correoDestino: String, asunto: String, mensaje: String): void
  }

  interface ProfesorOperacionRepository {
    + guardarLogin(profesor: Profesor, usuario: String): void
    + guardarNotificacion(profesor: Profesor, correoDestino: String, asunto: String, mensaje: String): void
    + guardarEvaluacion(profesor: Profesor, estudianteNombre: String, estudianteCorreo: String, codigoEstudiante: String, nota: double): void
  }

  interface CorreoRegistroRepository {
    + guardarCorreo(destino: String, asunto: String, mensaje: String, simulado: boolean): void
  }

  class PostgresAdministrativoOperacionRepository {
    - jdbcTemplate: JdbcTemplate
    + PostgresAdministrativoOperacionRepository(jdbcTemplate: JdbcTemplate)
    + guardarLogin(administrativo: Administrativo, usuario: String): void
    + guardarAprobacion(administrativo: Administrativo, codigoSolicitud: String, correoDestino: String): void
    + guardarNotificacion(administrativo: Administrativo, correoDestino: String, asunto: String, mensaje: String): void
  }

  class PostgresEstudianteOperacionRepository {
    - jdbcTemplate: JdbcTemplate
    + PostgresEstudianteOperacionRepository(jdbcTemplate: JdbcTemplate)
    + guardarLogin(estudiante: Estudiante, usuario: String): void
    + guardarNotificacion(estudiante: Estudiante, correoDestino: String, asunto: String, mensaje: String): void
  }

  class PostgresProfesorOperacionRepository {
    - jdbcTemplate: JdbcTemplate
    + PostgresProfesorOperacionRepository(jdbcTemplate: JdbcTemplate)
    + guardarLogin(profesor: Profesor, usuario: String): void
    + guardarNotificacion(profesor: Profesor, correoDestino: String, asunto: String, mensaje: String): void
    + guardarEvaluacion(profesor: Profesor, estudianteNombre: String, estudianteCorreo: String, codigoEstudiante: String, nota: double): void
  }

  class PostgresCorreoRegistroRepository {
    - jdbcTemplate: JdbcTemplate
    + PostgresCorreoRegistroRepository(jdbcTemplate: JdbcTemplate)
    + guardarCorreo(destino: String, asunto: String, mensaje: String, simulado: boolean): void
  }

  class DatabaseSchemaInitializer {
    - jdbcTemplate: JdbcTemplate
    + DatabaseSchemaInitializer(jdbcTemplate: JdbcTemplate)
    + run(args: ApplicationArguments): void
  }
}

package "model" {
  interface Aprobador {
    + aprobarSolicitud(codigoSolicitud: String): void
  }

  interface Notificable {
    + enviarNotificacion(mensaje: String): void
  }

  interface Autenticable {
    + login(usuario: String, password: String): void
  }

  interface Evaluador {
    + evaluar(estudiante: Estudiante, nota: double): void
  }

  abstract class Persona {
    - nombre: String
    - correo: String
    + Persona(nombre: String, correo: String)
    + getNombre(): String
    + getCorreo(): String
    + setNombre(nombre: String): void
    + setCorreo(correo: String): void
  }

  class Administrativo {
    - area: String
    + Administrativo(nombre: String, correo: String, area: String)
    + getArea(): String
    + setArea(area: String): void
    + aprobarSolicitud(codigoSolicitud: String): void
    + enviarNotificacion(mensaje: String): void
    + login(usuario: String, password: String): void
  }

  class Estudiante {
    - codigo: String
    + Estudiante(nombre: String, correo: String, codigo: String)
    + getCodigo(): String
    + setCodigo(codigo: String): void
    + enviarNotificacion(mensaje: String): void
    + login(usuario: String, password: String): void
  }

  class Profesor {
    - especialidad: String
    + Profesor(nombre: String, correo: String, especialidad: String)
    + getEspecialidad(): String
    + setEspecialidad(especialidad: String): void
    + evaluar(estudiante: Estudiante, nota: double): void
    + login(usuario: String, password: String): void
    + enviarNotificacion(mensaje: String): void
  }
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

- La API entra por `controller`, pasa por `service` y persiste en `repository`.
- Los `dto` son `record`, por eso exponen accesores y no setters.
- El `model` aplica herencia múltiple por interfaces y encapsula estado con getters/setters.
- `DatabaseSchemaInitializer` crea tablas al arrancar con `CREATE TABLE IF NOT EXISTS`.
