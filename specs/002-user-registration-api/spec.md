# Feature Specification: User Registration API

**Feature Branch**: `001-user-registration-api`  
**Created**: 2026-05-05  
**Status**: Draft  
**Input**: User description: "Como desarrollador requiero crear una API de registro de usuarios para almacenar la informacion de los mismos. Como criterios de aceptacion: El API debe ser con el context path /users, el API debe ser un tipo POST que recibe un JSON con los siguiente datos del usuario: nombre, apellido, direccion, telefono, correo. El servicio debe almacenar los datos del usuario en memoria, y el API debe responder los mismos datos del usuario con un IS de tipo UUID autogenereado. Validar que elc correo no sea repetido es decir debe ser unico. Validar que los campos nombre, apellido, direccion, telefono y correo sean obligatorios, si algun campo de los requeridos no se envia debera retornar un erro 400 indicando que campo debe faltar. Si el servicio funciona, debe retornar un status 201, si el usuario ya se encuentra creado debe retornar un 400 con un mensaje de usuario existente."

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Successful User Registration (Priority: P1)

As an external system or user client, I want to register a new user by providing their details, so that they can be stored and an identifier is assigned.

**Why this priority**: This is the primary functionality of the API.

**Independent Test**: Can be fully tested by sending a POST request to `/users` with all required fields and verifying the 201 response with the returned UUID.

**Acceptance Scenarios**:

1. **Given** a new valid user with `nombre`, `apellido`, `direccion`, `telefono`, and `correo`, **When** a POST request is made to `/users` with this JSON, **Then** the API returns a 201 status code and the response body contains the same details plus an auto-generated UUID `id`.

---

### User Story 2 - Validation of Mandatory Fields (Priority: P1)

As an external system or user client, I want the API to validate that all required fields are present to ensure complete data integrity.

**Why this priority**: Prevents incomplete data from being stored.

**Independent Test**: Can be fully tested by omitting one or more required fields and verifying the 400 response and error message.

**Acceptance Scenarios**:

1. **Given** a POST request payload missing the `nombre` field, **When** the request is made to `/users`, **Then** the API returns a 400 status code with a message indicating the missing field.
2. **Given** a POST request payload missing the `correo` field, **When** the request is made to `/users`, **Then** the API returns a 400 status code with a message indicating the missing field.

---

### User Story 3 - Unique Email Validation (Priority: P2)

As an external system or user client, I want the API to prevent duplicate registrations with the same email.

**Why this priority**: Ensures uniqueness of user accounts.

**Independent Test**: Can be fully tested by trying to register twice with the same email and verifying the 400 response on the second attempt.

**Acceptance Scenarios**:

1. **Given** a user is already registered with `correo` "test@example.com", **When** a new POST request is made to `/users` with the same `correo`, **Then** the API returns a 400 status code with a message stating the user already exists.

### Edge Cases

- What happens when an empty string is provided for a mandatory field? (Assumed: Treated as missing and returns 400).
- What happens when a very long string is provided? (Assumed: Handled gracefully).
- What happens with concurrent requests registering the same email at the exact same time? (Assumed: Handled safely).

## Clarifications
### Session 2026-05-05
- Q: What should be the structure of the JSON error response for 400 Bad Request? → A: Standard problem detail (RFC 7807)
- Q: Should the email address format be validated beyond simple presence? → A: Strict regex validation for standard email formats

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST expose a POST endpoint at the `/users` context path.
- **FR-002**: System MUST accept a JSON payload containing `nombre`, `apellido`, `direccion`, `telefono`, and `correo`.
- **FR-003**: System MUST store the registered user data in memory.
- **FR-004**: System MUST assign an auto-generated UUID to each successfully registered user.
- **FR-005**: System MUST validate that `nombre`, `apellido`, `direccion`, `telefono`, and `correo` are not missing in the payload, and that `correo` matches a standard valid email regex format.
- **FR-006**: System MUST return a 400 error indicating the missing field if any mandatory field is absent, formatted as an RFC 7807 Problem Detail JSON.
- **FR-007**: System MUST validate that the `correo` is unique among stored users.
- **FR-008**: System MUST return a 400 error with the message "usuario existente" if the email is already in use, formatted as an RFC 7807 Problem Detail JSON.
- **FR-009**: System MUST return a 201 status code along with the user's data and generated UUID upon successful registration.

### Key Entities *(include if feature involves data)*

- **User**: Represents a registered individual.
  - `id`: Auto-generated UUID.
  - `nombre`: First name.
  - `apellido`: Last name.
  - `direccion`: Address.
  - `telefono`: Phone number.
  - `correo`: Email address (must be unique).

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: 100% of successful registrations return a 201 status code and include a valid UUID.
- **SC-002**: 100% of duplicate email registration attempts are blocked and return a 400 status code.
- **SC-003**: 100% of requests missing mandatory fields are blocked and return a 400 status code indicating the exact missing field.

## Assumptions

- The in-memory storage will be cleared when the application restarts.
- Standard JSON formats are used for requests and responses.
