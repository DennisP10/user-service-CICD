# API Contract: User Registration API

## POST /users

Registers a new user in the system.

### Request Headers
- `X-API-Version`: 1 (Optional, defaults to 1)
- `Content-Type`: application/json

### Request Body (application/json)
```json
{
  "nombre": "Juan",
  "apellido": "Perez",
  "direccion": "Calle 123",
  "telefono": "555-1234",
  "correo": "juan.perez@example.com"
}
```

### Responses

#### 201 Created
Returns the created user data with the auto-generated UUID.
```json
{
  "id": "123e4567-e89b-12d3-a456-426614174000",
  "nombre": "Juan",
  "apellido": "Perez",
  "direccion": "Calle 123",
  "telefono": "555-1234",
  "correo": "juan.perez@example.com"
}
```

#### 400 Bad Request (Validation Error / Missing Fields / Invalid Format)
RFC 7807 Problem Detail JSON:
```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "nombre is required"
}
```

#### 400 Bad Request (Duplicate Email)
RFC 7807 Problem Detail JSON:
```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "usuario existente"
}
```
