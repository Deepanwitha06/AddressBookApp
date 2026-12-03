# Migration Notes

## Overview

This document records the migration and refactoring of **AddressBookApp** from the source repository (`https://github.com/Utakarsh-Jain/AddressBook`) to the target repository (`https://github.com/Deepanwitha06/AddressBookApp`), preserving all use cases on separate feature branches merged cleanly into `develop`.

---

## Repository & Branch Strategy

- **`main`**: Contains only `README.md`.
- **`develop`**: Contains the base Spring Boot project structure and all merged feature branches (`--no-ff`).
- **Feature Branches**:
  1. `feature/Section1-UC1-Setup`
  2. `feature/Section1-UC2-Rest-Controller`
  3. `feature/Section2-UC1-DTOModel`
  4. `feature/Section2-UC2-Service-Layer`
  5. `feature/Section2-UC3-In-Memory-Storage`

---

## Key Refactorings & Fixes Applied During Migration

1. **Externalized Configuration & Secrets Hygiene**
   - Replaced hardcoded datasource credentials (`root`/`root`) and fixed the trailing `}` typo in `spring.datasource.url` from the source repository (`jdbc:mysql://localhost:3306/addressbook_db}`) with environment-variable placeholders (`${SERVER_PORT:8080}`, `${DB_URL:...}`, `${DB_USERNAME:}`, `${DB_PASSWORD:}`) documented in `.env.example`.

2. **Java 21 Mockito / ByteBuddy Surefire Configuration**
   - Added `maven-dependency-plugin` (`properties` goal) and configured `maven-surefire-plugin` with `-javaagent:${net.bytebuddy:byte-buddy-agent:jar}` in `pom.xml` so Mockito executes cleanly on JDK 21 without self-attach pipe errors.

3. **Test Suite Integrity & Coverage**
   - Preserved `AddressbookApplicationTests` as a `@SpringBootTest` context-load smoke test (whereas the source repository had overwritten it with a duplicate controller test class named `AddressBookControllerTestss` in Section 2 UC2).
   - Kept `AddressBookControllerTest` dedicated to controller unit tests (direct invocation in UC2/UC1, Mockito-based verification in UC2/UC3).
   - Kept `AddressBookServiceImplTest` aligned with each stage (UC2 stateless service delegation, UC3 in-memory CRUD + `ContactNotFoundException` assertions).
   - Added `GlobalExceptionHandlerTest` to explicitly verify HTTP `404 Not Found` serialization for `ContactNotFoundException`.

4. **Thread Safety & Utility Class Hygiene**
   - Replaced plain `int idCounter` fields with `AtomicInteger` and synchronized in-memory CRUD operations in `AddressBookServiceImpl` for safe concurrent HTTP request handling.
   - Marked `AddressBookMapper` `final` with a private constructor so it cannot be instantiated.

---

## Verification Summary

- **Clean Build & Unit Tests (`.\mvnw.cmd clean package`)**:
  - `AddressbookApplicationTests`: 1 test, 0 failures, 0 errors, 0 skipped
  - `AddressBookControllerTest`: 5 tests, 0 failures, 0 errors, 0 skipped
  - `GlobalExceptionHandlerTest`: 1 test, 0 failures, 0 errors, 0 skipped
  - `AddressBookServiceImplTest`: 9 tests, 0 failures, 0 errors, 0 skipped
  - **Total**: **16 tests run, 0 failures, 0 errors, 0 skipped (`BUILD SUCCESS`)**
- **Live Startup & HTTP Endpoint Verification** (tested on port `18080`):
  - `GET /addressbook/` -> `200 OK`, `[]`
  - `POST /addressbook/create` -> `201 Created` with assigned `"id": 1`
  - `GET /addressbook/` -> `200 OK` with created contact
  - `GET /addressbook/get/1` -> `200 OK` with contact `id=1`
  - `PUT /addressbook/update/1` -> `200 OK` with updated `phoneNumber`
  - `GET /addressbook/get/99` -> `404 Not Found` with `{"error":"Contact Not Found","message":"Contact not found with ID: 99"}`
  - `DELETE /addressbook/delete/1` -> `200 OK`, `Contact deleted successfully with ID: 1`
  - `GET /addressbook/` -> `200 OK`, `[]`
