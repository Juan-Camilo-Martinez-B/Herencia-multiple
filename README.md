# Herencia Múltiple con APIs, SMTP Simulado y PostgreSQL

## ¿Para qué sirve esta app?

Esta aplicación modela un escenario académico con tres roles:

- Administrativo
- Estudiante
- Profesor

El objetivo es aplicar Programación Orientada a Objetos con herencia múltiple mediante interfaces en Java, exponer operaciones por APIs REST y registrar la actividad en PostgreSQL usando arquitectura por capas.

## Arquitectura por capas

La solución está separada por responsabilidades:

- `model`: entidades de dominio y contratos de herencia múltiple (`Aprobador`, `Notificable`, `Autenticable`, `Evaluador`)
- `dto`: contratos de entrada/salida de la API
- `controller`: endpoints HTTP
- `service`: lógica de negocio y orquestación de casos de uso
- `repository`: persistencia con JDBC hacia PostgreSQL

## Herencia múltiple en Java

Se implementa por interfaces:

- `Administrativo extends Persona implements Aprobador, Notificable, Autenticable`
- `Estudiante extends Persona implements Notificable, Autenticable`
- `Profesor extends Persona implements Evaluador, Autenticable, Notificable`

`Persona` encapsula atributos comunes (`nombre`, `correo`) y validaciones.  
Cada clase concreta agrega su propio atributo:

- Administrativo: `area`
- Estudiante: `codigo`
- Profesor: `especialidad`

## APIs disponibles

Base URL local:

- `http://localhost:8081`

Endpoints:

- `POST /api/administrativos/login`
- `POST /api/administrativos/aprobaciones`
- `POST /api/administrativos/notificaciones`
- `POST /api/estudiantes/login`
- `POST /api/estudiantes/notificaciones`
- `POST /api/profesores/login`
- `POST /api/profesores/notificaciones`
- `POST /api/profesores/evaluaciones`

## Flujo general de la aplicación

1. El cliente envía un JSON al endpoint correspondiente.
2. El controller recibe el DTO y delega al service.
3. El service instancia el modelo, ejecuta reglas de negocio y validaciones.
4. Si corresponde notificación, se ejecuta el flujo de correo simulado.
5. El repository registra operación y/o correo en PostgreSQL.
6. Se retorna un `ApiResponseDto` con operación, mensaje y fecha.

## Correo simulado (bloqueado)

La lógica de correo está presente pero bloqueada para envío real.  
Se registra en la tabla `correo_registro` marcando `simulado=true`.

Propiedad de control:

- `app.mail.locked-simulation=true`

## Conexión a base de datos

La app usa PostgreSQL por `spring.datasource.*` en `application.properties`.
Para uso con Docker en este proyecto se usa:

- `spring.datasource.url=jdbc:postgresql://localhost:5433/herencia_multiple`

Las tablas se crean automáticamente al iniciar la app desde `DatabaseSchemaInitializer` con `CREATE TABLE IF NOT EXISTS`.

## Ejecución

1. Configura PostgreSQL y credenciales en `application.properties` o variables de entorno.
2. Ejecuta:

```bash
./mvnw.cmd spring-boot:run
```

3. Prueba endpoints en:

- `http://localhost:8081`
