# Guía Postman para cargar datos en PostgreSQL

## Objetivo

Usar los endpoints REST para que la aplicación registre datos en base de datos:

- operaciones de administrativos
- operaciones de estudiantes
- operaciones de profesores
- registro de correos simulados

## Requisitos previos

1. App levantada en `http://localhost:8081`
2. PostgreSQL activo y accesible por configuración de `application.properties`
3. Base de datos creada (`herencia_multiple` o la que configures)
4. Si PostgreSQL está en Docker, exponer puerto `5433:5432` y usar:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/herencia_multiple
spring.datasource.username=admin
spring.datasource.password=admin123
```

## Configuración de colección en Postman

- Crea una Collection: `HerenciaMultipleAPI`
- Crea variable de colección:
  - `baseUrl = http://localhost:8081`

## Requests sugeridos

### 1) Login administrativo

**POST** `{{baseUrl}}/api/administrativos/login`

```json
{
  "nombre": "Ana Lopez",
  "correo": "ana@ucc.edu",
  "area": "Registro",
  "usuario": "ana.admin",
  "password": "12345"
}
```

### 2) Aprobación administrativa

**POST** `{{baseUrl}}/api/administrativos/aprobaciones`

```json
{
  "nombre": "Ana Lopez",
  "correo": "ana@ucc.edu",
  "area": "Registro",
  "codigoSolicitud": "SOL-2026-001",
  "correoDestino": "estudiante@ucc.edu"
}
```

### 3) Notificación de estudiante

**POST** `{{baseUrl}}/api/estudiantes/notificaciones`

```json
{
  "nombre": "Carlos Perez",
  "correo": "carlos@ucc.edu",
  "codigo": "EST-1001",
  "correoDestino": "profesor@ucc.edu",
  "asunto": "Consulta académica",
  "mensaje": "Necesito apoyo con el taller"
}
```

### 4) Evaluación de profesor

**POST** `{{baseUrl}}/api/profesores/evaluaciones`

```json
{
  "profesorNombre": "Laura Diaz",
  "profesorCorreo": "laura@ucc.edu",
  "especialidad": "POO",
  "estudianteNombre": "Carlos Perez",
  "estudianteCorreo": "carlos@ucc.edu",
  "codigoEstudiante": "EST-1001",
  "nota": 4.5
}
```

## Qué se guarda en la base de datos

Al ejecutar los requests anteriores se llenan tablas:

- `administrativo_operaciones`
- `estudiante_operaciones`
- `profesor_operaciones`
- `correo_registro`

## Consultas SQL de verificación

```sql
SELECT * FROM administrativo_operaciones ORDER BY id DESC;
SELECT * FROM estudiante_operaciones ORDER BY id DESC;
SELECT * FROM profesor_operaciones ORDER BY id DESC;
SELECT * FROM correo_registro ORDER BY id DESC;
```

## Notas importantes

- El correo está simulado: no se envía a SMTP real.
- Las tablas se crean automáticamente si no existen.
- Si un campo obligatorio llega vacío, la API responde error de validación.
