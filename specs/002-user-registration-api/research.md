# Research: User Registration API

## Storage
- **Decision**: `ConcurrentHashMap` within an `InMemoryUserRepository` class.
- **Rationale**: Meets the requirement to store data in memory and ensures thread safety for concurrent requests. Avoids the overhead of embedding a database (like H2), fulfilling the YAGNI principle.
- **Alternatives considered**: Embedded H2 database (rejected to keep it as simple as possible for an in-memory requirement), `ArrayList` (rejected due to lack of thread safety and O(N) email lookup time).

## API Versioning
- **Decision**: Media Type or Custom Header Versioning (e.g., `X-API-Version: 1`).
- **Rationale**: The user explicitly requested the context path `/users` in the spec, but also requested good API versioning practices. Using a header or media type satisfies both constraints without altering the exact URI path requested.
- **Alternatives considered**: URI Versioning (e.g., `/v1/users` - conflicts with strict `/users` path requirement).

## Centralized Logging (AOP)
- **Decision**: Spring AOP `@Aspect` logging interceptor.
- **Rationale**: Fulfills the user's specific requirement for AOP centralized logging to remove logging concerns from the business logic layer.
- **Alternatives considered**: Standard SLF4J logging scattered in controllers/services (rejected due to explicit AOP requirement).

## Architecture
- **Decision**: Strict N-Layer Architecture (Controller, Service, Domain, Repository, DTO, Exceptions).
- **Rationale**: Explicitly required by the user. Ensures separation of concerns and SOLID principles. Domain entities remain isolated from DTOs.
