# AddressBookApp – Spring Boot REST API

## Project Overview

**AddressBookApp** is a backend REST API developed with Spring Boot, Java 21, and Maven. It implements a clean layered architecture separating Controller, Service, Model, DTO, Mapper, and Global Exception Handling components to manage contacts using an in-memory store.

### Key Capabilities

- Retrieve all stored contacts (`GET /addressbook/`)
- Retrieve a single contact by unique ID (`GET /addressbook/get/{id}`)
- Create a new contact with auto-generated ID (`POST /addressbook/create`)
- Update an existing contact by ID (`PUT /addressbook/update/{id}`)
- Delete a contact by ID (`DELETE /addressbook/delete/{id}`)
- Return structured `404 Not Found` JSON error payloads for missing contact IDs via `@RestControllerAdvice`

> **Note:** Contact records are currently stored in an in-memory `ArrayList` in `AddressBookServiceImpl`, so data is reset when the application restarts. MySQL driver and datasource configuration placeholders are prepared for future database persistence.

---

## Technologies Used

- **Language:** Java 21
- **Framework:** Spring Boot 4.1.2 (`spring-boot-starter-web`, `spring-boot-devtools`, `spring-boot-starter-test`)
- **Build Tool:** Apache Maven 3.10.0 (via Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Testing:** JUnit 5, Mockito (with explicit `byte-buddy-agent` configuration in `pom.xml`)
- **Server:** Embedded Apache Tomcat
- **Logging:** SLF4J / Logback
- **Future Persistence Driver:** MySQL Connector/J (`mysql-connector-j`)

---

## Project Structure

```text
AddressBookApp/
├── .env.example
├── .gitattributes
├── .gitignore
├── MIGRATION_NOTES.md
├── README.md
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/addressbook/
    │   │   ├── AddressBookApplication.java
    │   │   ├── controller/
    │   │   │   └── AddressBookController.java
    │   │   ├── dto/
    │   │   │   └── AddressBookDTO.java
    │   │   ├── exception/
    │   │   │   ├── ContactNotFoundException.java
    │   │   │   └── GlobalExceptionHandler.java
    │   │   ├── mapper/
    │   │   │   └── AddressBookMapper.java
    │   │   ├── model/
    │   │   │   └── AddressBook.java
    │   │   └── service/
    │   │       ├── AddressBookService.java
    │   │       └── AddressBookServiceImpl.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/addressbook/
            ├── AddressbookApplicationTests.java
            ├── controller/
            │   └── AddressBookControllerTest.java
            ├── exception/
            │   └── GlobalExceptionHandlerTest.java
            └── service/
                └── AddressBookServiceImplTest.java
```

---

## Implemented Use Cases & Branch History

| Branch | Use Case | Summary |
|---|---|---|
| `feature/Section1-UC1-Setup` | Section 1 – UC1 | Bootstrapped Spring Boot application entry point, base properties, and context load test |
| `feature/Section1-UC2-Rest-Controller` | Section 1 – UC2 | Created `AddressBookController` with GET, POST, PUT, DELETE endpoints, SLF4J logging, MySQL config placeholders, and controller unit tests |
| `feature/Section2-UC1-DTOModel` | Section 2 – UC1 | Added `AddressBook` domain model, `AddressBookDTO`, and `AddressBookMapper` |
| `feature/Section2-UC2-Service-Layer` | Section 2 – UC2 | Introduced `AddressBookService` and `AddressBookServiceImpl`, constructor-injected into `AddressBookController`, with Mockito controller tests and service tests |
| `feature/Section2-UC3-In-Memory-Storage` | Section 2 – UC3 | Implemented thread-safe in-memory `ArrayList` CRUD storage, contact IDs in DTOs, `ContactNotFoundException`, and `GlobalExceptionHandler` |

---

## REST API Endpoints

Base path: `/addressbook`

| HTTP Method | Endpoint | Request Body | Success Status | Description |
|---|---|---|---|---|
| `GET` | `/addressbook/` | — | `200 OK` | Retrieve all contacts |
| `GET` | `/addressbook/get/{id}` | — | `200 OK` | Retrieve a contact by ID |
| `POST` | `/addressbook/create` | `AddressBookDTO` JSON | `201 Created` | Create a new contact |
| `PUT` | `/addressbook/update/{id}` | `AddressBookDTO` JSON | `200 OK` | Update an existing contact |
| `DELETE` | `/addressbook/delete/{id}` | — | `200 OK` | Delete a contact by ID |

### Sample Payloads

**Create Contact Request (`POST /addressbook/create`)**

```json
{
  "firstName": "Deepanwitha",
  "lastName": "Chennamsetti",
  "phoneNumber": "9876543210"
}
```

**Create Contact Response (`201 Created`)**

```json
{
  "id": 1,
  "firstName": "Deepanwitha",
  "lastName": "Chennamsetti",
  "phoneNumber": "9876543210"
}
```

**Contact Not Found Response (`404 Not Found`)**

```json
{
  "error": "Contact Not Found",
  "message": "Contact not found with ID: 99"
}
```

---

## Configuration

See [`.env.example`](.env.example) and [`src/main/resources/application.properties`](src/main/resources/application.properties):

- `SERVER_PORT` (default `8080`)
- `DB_URL` (default `jdbc:mysql://localhost:3306/addressbook_db`)
- `DB_USERNAME` (default empty)
- `DB_PASSWORD` (default empty)

---

## Build, Test, and Run

### Prerequisites

- Java 21 (`JAVA_HOME` pointing to JDK 21)

### Run Tests

Windows (PowerShell):

```powershell
.\mvnw.cmd test
```

Linux / macOS:

```bash
./mvnw test
```

### Build Executable JAR

```powershell
.\mvnw.cmd clean package
```

### Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

Or run the packaged JAR:

```powershell
java -jar target/addressbook-0.0.1-SNAPSHOT.jar
```

The API will be available at `http://localhost:8080/addressbook/`.
