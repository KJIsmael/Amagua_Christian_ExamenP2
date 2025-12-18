# BanQuito - API de Gestión de Sucursales y Feriados

API REST desarrollada con Spring Boot para la gestión de sucursales del Banco BanQuito y sus respectivos feriados.

## Descripción

Sistema de gestión de sucursales bancarias que permite:

- Crear y administrar sucursales
- Gestionar feriados por sucursal
- Actualizar información de contacto
- Verificar si una fecha específica es feriado
- Consultar listados completos de sucursales y feriados

## Tecnologías

- **Java 21**
- **Spring Boot 3.5.8**
- **Spring Data MongoDB**
- **MongoDB**
- **Lombok**
- **Swagger/OpenAPI 3** (Documentación)
- **Maven** (Gestión de dependencias)

## Requisitos Previos

1. **Java JDK 21** o superior
2. **MongoDB** corriendo en `localhost:27017`

Aquí podrás:
- Ver todos los endpoints documentados
- Probar cada endpoint directamente desde el navegador
- Ver los esquemas de Request y Response
- Ejecutar peticiones sin necesidad de Postman

### OpenAPI JSON

Documentación en formato JSON:
```
http://localhost:8080/api-docs
```

## Endpoints

### Gestión de Sucursales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| **GET** | `/api/branches` | Obtener todas las sucursales |
| **POST** | `/api/branches` | Crear una nueva sucursal |
| **GET** | `/api/branches/{id}` | Obtener sucursal por ID |
| **PATCH** | `/api/branches/{id}/phone` | Actualizar teléfono |

### Gestión de Feriados

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| **POST** | `/api/branches/{id}/holidays` | Agregar feriado a sucursal |
| **DELETE** | `/api/branches/{id}/holidays/{date}` | Eliminar feriado |
| **GET** | `/api/branches/{id}/holidays` | Listar feriados de sucursal |
| **GET** | `/api/branches/{id}/holidays/check?date={fecha}` | Verificar si es feriado |

## Ejemplos de Uso

### Crear una Sucursal

**Request:**
```bash
curl -X POST http://localhost:8080/api/branches \
  -H "Content-Type: application/json" \
  -d '{
    "emailAddress": "sucursal.centro@banquito.com",
    "name": "Sucursal Centro",
    "phoneNumber": "0991234567"
  }'
```

**Response (201 Created):**
```json
{
  "id": "676189ab12345678901234ab",
  "emailAddress": "sucursal.centro@banquito.com",
  "name": "Sucursal Centro",
  "phoneNumber": "0991234567",
  "state": "ACTIVE",
  "creationDate": "2025-12-17T19:45:00",
  "lastModifiedDate": "2025-12-17T19:45:00",
  "branchHolidays": []
}
```

### Agregar un Feriado

**Request:**
```bash
curl -X POST http://localhost:8080/api/branches/{id}/holidays \
  -H "Content-Type: application/json" \
  -d '{
    "date": "2025-12-25",
    "name": "Navidad"
  }'
```

### Verificar si una Fecha es Feriado

**Request:**
```bash
curl -X GET "http://localhost:8080/api/branches/{id}/holidays/check?date=2025-12-25"
```

**Response (200 OK):**
```json
{
  "isHoliday": true,
  "message": "La fecha 2025-12-25 es un feriado: Navidad"
}
```

## Base de Datos

### MongoDB

La aplicación utiliza MongoDB para almacenar las sucursales y feriados.

**Configuración:** `application.properties`
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/banquito
spring.data.mongodb.database=banquito
```

## Estructura del Proyecto

```
src/main/java/com/BanQuito/Feriado/demo/
├── config/
│   └── OpenApiConfig.java          # Configuración Swagger
├── controller/
│   └── BranchController.java       # Endpoints REST
├── dto/
│   ├── BranchRequest.java          # DTOs de entrada
│   ├── BranchResponse.java         # DTOs de salida
│   ├── BranchHolidayRequest.java
│   ├── BranchHolidayResponse.java
│   ├── UpdatePhoneRequest.java
│   └── HolidayCheckResponse.java
├── exception/
│   ├── BranchNotFoundException.java
│   ├── HolidayNotFoundException.java
│   ├── HolidayAlreadyExistsException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java # Manejo global de errores
├── model/
│   ├── Branch.java                 # Entidad MongoDB
│   └── BranchHoliday.java          # Subdocumento
├── repository/
│   └── BranchRepository.java       # Acceso a MongoDB
├── service/
│   └── BranchService.java          # Lógica de negocio
└── DemoApplication.java            # Clase principal
```

## Validaciones

La API incluye validaciones automáticas:

- Email válido
- Campos obligatorios no vacíos
- Longitud mínima/máxima de campos
- Prevención de feriados duplicados
- Manejo de recursos no encontrados

## Pruebas

### Con Swagger UI
1. Abrir http://localhost:8080/swagger-ui.html
2. Seleccionar un endpoint
3. Hacer clic en "Try it out"
4. Completar los datos
5. Hacer clic en "Execute"

Secuencia de Prueba Recomendada:

1. Crear una sucursal (POST /api/branches)
2. Listar sucursales (GET /api/branches) - verás la que creaste
3. Obtener por ID (GET /api/branches/{id}) - usa el ID que te devolvió
4. Agregar feriados (POST /api/branches/{id}/holidays) - agregar 2-3 feriados
5. Listar feriados (GET /api/branches/{id}/holidays)
6. Verificar fecha (GET /api/branches/{id}/holidays/check?date=2025-12-25)
7. Actualizar teléfono (PUT /api/branches/{id}/phone)
8. Eliminar un feriado (DELETE /api/branches/{id}/holidays/{date})

## Logs

La aplicación genera logs detallados de todas las operaciones:

```
INFO: API: Solicitud para crear sucursal: Sucursal Centro
INFO: Creando nueva sucursal con nombre: Sucursal Centro
INFO: Sucursal creada exitosamente con ID: 676189ab12345678901234ab
```

## Manejo de Errores

La API retorna respuestas estructuradas para todos los errores:

**Ejemplo - Sucursal no encontrada (404):**
```json
{
  "timestamp": "2025-12-17T19:50:00",
  "status": 404,
  "error": "Sucursal No Encontrada",
  "message": "Sucursal no encontrada con ID: 676189ab11111111111111ab",
  "path": "/api/branches/676189ab11111111111111ab"
}
```

**Ejemplo - Validación (400):**
```json
{
  "timestamp": "2025-12-17T19:50:00",
  "status": 400,
  "error": "Error de Validación",
  "message": "emailAddress: El correo electrónico debe tener un formato válido",
  "path": "/api/branches"
}
```

## Autor

Amagua Castañeda Christian Ismael