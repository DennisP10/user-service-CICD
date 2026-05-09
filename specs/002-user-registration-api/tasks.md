---
description: "Task list for User Registration API implementation"
---

# Tasks: User Registration API

**Input**: Design documents from `/specs/002-user-registration-api/`
**Prerequisites**: plan.md, spec.md, research.md, data-model.md, contracts/api.md

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [x] T001 Initialize Spring Boot 3/Java 17 project with Web, Validation, and AOP dependencies
- [x] T002 [P] Create N-Layer directory structure (controller, service, domain, repository, dto, exceptions, aspect)
- [x] T003 [P] Setup global exception handling for RFC 7807 problem details in `GlobalExceptionHandler.java`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

- [x] T004 Create `UserAlreadyExistsException` and `ValidationException` in `src/main/java/com/cat/user_service/exceptions/`
- [x] T005 [P] Implement AOP Centralized Logging in `src/main/java/com/cat/user_service/aspect/LoggingAspect.java`
- [x] T006 [P] Create Domain Entity `User` in `src/main/java/com/cat/user_service/domain/User.java`
- [x] T007 Create `UserRepository` interface and `InMemoryUserRepository` implementation (with ConcurrentHashMap) in `src/main/java/com/cat/user_service/repository/`

**Checkpoint**: Foundation ready - user story implementation can now begin

---

## Phase 3: User Story 1 - Successful User Registration (Priority: P1) 🎯 MVP

**Goal**: Register a new user by providing their details, so that they can be stored and a UUID is assigned.

**Independent Test**: Send a POST request to `/users` with all required fields and verify the 201 response with the returned UUID.

### Tests for User Story 1
- [x] T008 [P] [US1] Write unit tests for successful user creation in `src/test/java/com/cat/user_service/service/UserServiceTest.java`
- [x] T009 [P] [US1] Write integration test for POST `/users` success scenario in `src/test/java/com/cat/user_service/integration/UserControllerIntegrationTest.java`

### Implementation for User Story 1
- [x] T010 [P] [US1] Create `UserRegistrationRequest` DTO in `src/main/java/com/cat/user_service/dto/UserRegistrationRequest.java`
- [x] T011 [P] [US1] Create `UserResponse` DTO in `src/main/java/com/cat/user_service/dto/UserResponse.java`
- [x] T012 [US1] Implement `UserService` interface and `UserServiceImpl` for basic creation in `src/main/java/com/cat/user_service/service/`
- [x] T013 [US1] Implement `UserController` POST `/users` endpoint returning 201 in `src/main/java/com/cat/user_service/controller/UserController.java` (Support `X-API-Version` header)

**Checkpoint**: User Registration MVP works for the happy path.

---

## Phase 4: User Story 2 - Validation of Mandatory Fields (Priority: P1)

**Goal**: Validate that all required fields are present and emails are valid to ensure complete data integrity.

**Independent Test**: Omit required fields or send invalid email and verify the 400 response (RFC 7807).

### Tests for User Story 2
- [x] T014 [P] [US2] Write unit tests for missing fields and bad email format in `UserServiceTest.java`
- [x] T015 [P] [US2] Write integration tests for 400 validation errors in `UserControllerIntegrationTest.java`

### Implementation for User Story 2
- [x] T016 [US2] Add JSR-380 validation annotations (`@NotBlank`, `@Email`) to `UserRegistrationRequest.java`
- [x] T017 [US2] Update `UserController` with `@Valid` to trigger validation
- [x] T018 [US2] Update `GlobalExceptionHandler` to handle `MethodArgumentNotValidException` and format as RFC 7807 Problem Detail

**Checkpoint**: Mandatory field and email format validation is active.

---

## Phase 5: User Story 3 - Unique Email Validation (Priority: P2)

**Goal**: Prevent duplicate registrations with the same email.

**Independent Test**: Register twice with the same email and verify the 400 response on the second attempt.

### Tests for User Story 3
- [x] T019 [P] [US3] Write unit tests for duplicate email rejection in `UserServiceTest.java`
- [x] T020 [P] [US3] Write integration tests for duplicate email 400 response in `UserControllerIntegrationTest.java`

### Implementation for User Story 3
- [x] T021 [US3] Implement email uniqueness check in `InMemoryUserRepository.java`
- [x] T022 [US3] Update `UserServiceImpl` to throw `UserAlreadyExistsException` if email exists
- [x] T023 [US3] Update `GlobalExceptionHandler` to handle `UserAlreadyExistsException` and return 400 with "usuario existente" (RFC 7807 format)

**Checkpoint**: Email uniqueness is enforced.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Final verification and documentation.

- [x] T024 [P] Run all unit and integration tests (`./gradlew test`)
- [x] T025 [P] Verify `quickstart.md` commands work against the running application

---

## Dependencies & Execution Order

- **Phase 1 & 2**: Sequential execution required to establish the N-Layer base.
- **Phase 3 (US1)**: Must be completed first to establish the happy path.
- **Phase 4 & 5 (US2 & US3)**: Can be implemented in parallel once US1's basic controller and service are in place.

---

## Implementation Strategy

### MVP First
1. Complete Setup and Foundational tasks.
2. Complete User Story 1 (Happy Path). 
3. This delivers the core registration capability.

### Incremental Delivery
1. After MVP, tackle User Story 2 to harden the API against bad input.
2. Finally, tackle User Story 3 to enforce business rules (uniqueness).
