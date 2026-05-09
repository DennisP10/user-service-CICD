# Data Model: User Registration API

## Entities

### User (Domain)
Represents a registered individual in the system.

**Fields**:
- `id` (UUID): Auto-generated unique identifier.
- `nombre` (String): First name. (Required, not blank)
- `apellido` (String): Last name. (Required, not blank)
- `direccion` (String): Address. (Required, not blank)
- `telefono` (String): Phone number. (Required, not blank)
- `correo` (String): Email address. (Required, standard valid email regex format, unique across all users)

**State Transitions**:
- *Transient* -> *Stored*: Upon successful validation and saving to the in-memory repository.
