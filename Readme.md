# TP7 - JAX-RS REST API with Spring Boot

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-brightgreen)
![JAX-RS](https://img.shields.io/badge/JAX--RS-Jersey-blue)
![H2 Database](https://img.shields.io/badge/Database-H2-blue)

## Description
This project is a RESTful web service built using **JAX-RS (Jersey)** and **Spring Boot**. It provides a complete CRUD API for managing bank accounts (Compte) with support for both JSON and XML formats.

## Screenshots

### Application Running
![Application Console](screenshots/app-running.png)

### H2 Database Console
![H2 Console Login](screenshots/h2-console-login.png)
![H2 Database Tables](screenshots/h2-database.png)

### API Testing

#### GET All Accounts
![GET All Accounts](screenshots/get-all-accounts.png)

#### GET Account by ID
![GET Account by ID](screenshots/get-account-by-id.png)

#### POST - Create Account
![POST Create Account](screenshots/post-create-account.png)

#### PUT - Update Account
![PUT Update Account](screenshots/put-update-account.png)

#### DELETE Account
![DELETE Account](screenshots/delete-account.png)

## Technologies Used
- **Spring Boot 3.5.7**
- **Jersey (JAX-RS)** - REST API implementation
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database
- **Lombok** - Reduce boilerplate code
- **JAXB** - XML binding support
- **Maven** - Build and dependency management

## Project Structure
```
src/
├── main/
│   ├── java/ma/ws/jaxrs/
│   │   ├── JaxrsApplication.java          # Main application with data initialization
│   │   ├── Tp7JaxrsApplication.java       # Alternative main application
│   │   ├── config/
│   │   │   └── MyConfig.java              # Jersey configuration
│   │   ├── controllers/
│   │   │   └── CompteRestJaxRSAPI.java    # REST API endpoints
│   │   ├── entities/
│   │   │   ├── Compte.java                # Account entity
│   │   │   └── TypeCompte.java            # Account type enum
│   │   └── repositories/
│   │       └── CompteRepository.java      # JPA repository
│   └── resources/
│       └── application.properties         # Application configuration
└── test/
    └── java/ma/ws/jaxrs/
        └── Tp7JaxrsApplicationTests.java  # Unit tests
```

## Configuration

### Application Properties
```properties
spring.application.name=jaxrs
spring.datasource.url=jdbc:h2:mem:banque
server.port=8082
```

## Installation and Setup

### Prerequisites
- Java 17 or higher
- Maven (or use the included Maven Wrapper)

### Steps to Run

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd TP7-JAXRS-main
   ```

2. **Build the project**
   ```bash
   ./mvnw clean install
   ```
   Or on Windows:
   ```bash
   .\mvnw.cmd clean install
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```
   Or on Windows:
   ```bash
   .\mvnw.cmd spring-boot:run
   ```

4. **Access the application**
   - API Base URL: `http://localhost:8082/banque`
   - H2 Console: `http://localhost:8082/h2-console`

### H2 Database Console Access
- **JDBC URL**: `jdbc:h2:mem:banque`
- **Driver Class**: `org.h2.Driver`
- **Username**: `sa`
- **Password**: *(leave empty)*

## API Endpoints

### Base URL
```
http://localhost:8082/banque
```

### 1. Get All Accounts
**GET** `/banque/comptes`

**Response (JSON):**
```json
[
  {
    "id": 1,
    "solde": 902.8290485411,
    "dateCreation": "2025-10-31",
    "type": "EPARGNE"
  },
  {
    "id": 2,
    "solde": 618.8325809905246,
    "dateCreation": "2025-10-31",
    "type": "COURANT"
  }
]
```

### 2. Get Account by ID
**GET** `/banque/comptes/{id}`

**Example:** `GET /banque/comptes/1`

**Response (JSON):**
```json
{
  "id": 1,
  "solde": 902.8290485411,
  "dateCreation": "2025-10-31",
  "type": "EPARGNE"
}
```

### 3. Create New Account
**POST** `/banque/comptes`

**Request Body (JSON):**
```json
{
  "solde": 5000.0,
  "dateCreation": "2024-12-20T14:30:00",
  "type": "COURANT"
}
```

**Response (JSON):**
```json
{
  "id": 4,
  "solde": 5000.0,
  "dateCreation": "2024-12-20T14:30:00",
  "type": "COURANT"
}
```

### 4. Update Account
**PUT** `/banque/comptes/{id}`

**Request Body (JSON):**
```json
{
  "solde": 7530.75,
  "dateCreation": "2024-10-30",
  "type": "EPARGNE"
}
```

**Response (JSON):**
```json
{
  "id": 1,
  "solde": 7530.75,
  "dateCreation": "2024-10-30",
  "type": "EPARGNE"
}
```

### 5. Delete Account
**DELETE** `/banque/comptes/{id}`

**Example:** `DELETE /banque/comptes/1`

**Response:** `204 No Content`

## Entity Model

### Compte (Account)
| Field | Type | Description |
|-------|------|-------------|
| id | Long | Unique identifier (auto-generated) |
| solde | double | Account balance |
| dateCreation | Date | Account creation date |
| type | TypeCompte | Account type (COURANT or EPARGNE) |

### TypeCompte (Account Type)
- **COURANT** - Checking account
- **EPARGNE** - Savings account

## Sample Data
On application startup, the following sample accounts are automatically created:
- 3 accounts with random balances (0-9000)
- Mix of COURANT and EPARGNE account types
- All accounts created with the current date

## Testing with Postman/Insomnia

### Headers
- `Content-Type: application/json` (for JSON)
- `Content-Type: application/xml` (for XML)
- `Accept: application/json` or `Accept: application/xml`

### Example cURL Commands

**Get all accounts:**
```bash
curl -X GET http://localhost:8082/banque/comptes \
  -H "Accept: application/json"
```

**Create an account:**
```bash
curl -X POST http://localhost:8082/banque/comptes \
  -H "Content-Type: application/json" \
  -d '{"solde": 5000, "dateCreation": "2024-12-20", "type": "COURANT"}'
```

**Update an account:**
```bash
curl -X PUT http://localhost:8082/banque/comptes/1 \
  -H "Content-Type: application/json" \
  -d '{"solde": 7530.75, "dateCreation": "2024-10-30", "type": "EPARGNE"}'
```

**Delete an account:**
```bash
curl -X DELETE http://localhost:8082/banque/comptes/1
```

## Development

### Build without running tests
```bash
./mvnw clean compile -DskipTests
```

### Run tests
```bash
./mvnw test
```

### Package as JAR
```bash
./mvnw clean package
```

### Run the JAR
```bash
java -jar target/TP7-JAXRS-0.0.1-SNAPSHOT.jar
```

## Troubleshooting

### Port already in use
If port 8082 is already in use, change it in `application.properties`:
```properties
server.port=8083
```

### H2 Console not accessible
Ensure H2 console is enabled in `application.properties`:
```properties
spring.h2.console.enabled=true
```

