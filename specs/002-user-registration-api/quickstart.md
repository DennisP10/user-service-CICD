# Quickstart: User Registration API

## Prerequisites
- Java 17+
- Gradle

## Running the Application
1. Run the Spring Boot application using Gradle wrapper:
   ```bash
   ./gradlew bootRun
   ```

2. The server will start on port 8080.

## Testing the API

**Register a User**:
```bash
curl -X POST http://localhost:8080/users \
     -H "Content-Type: application/json" \
     -H "X-API-Version: 1" \
     -d '{
           "nombre": "Adrian",
           "apellido": "Gomez",
           "direccion": "Avenida Siempre Viva",
           "telefono": "1234567890",
           "correo": "adrian@example.com"
         }'
```
