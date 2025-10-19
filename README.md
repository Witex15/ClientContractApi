# Client Contract API

## Overview
This Spring Boot application provides a RESTful API for managing insurance clients (Person or Company) and their contracts. It supports CRUD operations, contract management, validation, and performant queries, with data persisted in PostgreSQL database.

## Prerequisites
- Java 17 or higher
- PostgreSQL 12 or higher
- Maven 3.6+ (or use the included Maven wrapper)

## Database Setup
1. **Install PostgreSQL** (if not already installed):
   - macOS: `brew install postgresql`
   - Ubuntu: `sudo apt-get install postgresql`
   - Windows: Download from [postgresql.org](https://www.postgresql.org/download/)

2. **Create the database:**
   ```sh
   psql -U postgres
   CREATE DATABASE clientcontractdb;
   CREATE USER your_user WITH PASSWORD 'yourpassword';
   GRANT ALL PRIVILEGES ON DATABASE clientcontractdb TO your_user;
   \q
   ```

3. **Configure database credentials** (if different from defaults):
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/clientcontractdb
   spring.datasource.username=your_user
   spring.datasource.password=your_password
   ```

## How to Run
1. **Clone the repository:**
   ```sh
   git clone https://github.com/Witex15/ClientContractApi.git
   cd ClientContractApi
   ```
   
2. **Build and run the application:**
   ```sh
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```
   Or on Windows:
   ```cmd
   mvnw.cmd clean install
   mvnw.cmd spring-boot:run
   ```

3. **Access the API:**
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - Base URL: `http://localhost:8080`
   - Contracts: `http://localhost:8080/api/contracts`
   - Clients: `http://localhost:8080/clients`

## API Endpoints
- `POST /clients/person` – Create a person client
- `POST /clients/company` – Create a company client
- `GET /clients/{id}` – Get client details
- `PUT /clients/person/{id}` – Update person (except birthdate)
- `PUT /clients/company/{id}` – Update company (except companyIdentifier)
- `DELETE /clients/{id}` – Delete client (sets contracts' end date to now)
- `POST /api/contracts` – Create contract for client
- `PUT /api/contracts/{id}` – Update contract cost (updates updateDate)
- `GET /api/contracts/client/{clientId}?updateDate=YYYY-MM-DD` – List active contracts (optional filter)
- `GET /api/contracts/client/{clientId}/sum` – Sum of all active contract costs

## Architecture/Design Explanation

**Layered Architecture**: The API follows a clean 3-tier architecture: Controllers handle HTTP requests/responses, Services contain business logic and transaction management, and Repositories manage database operations. This separation ensures maintainability and testability.

**Domain Modeling**: Client is an abstract base class using JPA inheritance (JOINED strategy) with Person and Company as concrete implementations. This allows polymorphic queries while maintaining specific attributes (birthdate for Person, companyIdentifier for Company). Contracts use ManyToOne relationship with cascade handling for deletion scenarios.

**Validation Strategy**: Multi-layer validation using Jakarta Bean Validation (@NotBlank, @Email, @Pattern, @Past, @DecimalMin) at DTO level, plus custom @ValidContractDates annotation for cross-field validation. Models also have constraints for database integrity.

**Performance Optimization**: Active contract sum uses database-level aggregation (SQL SUM) instead of fetching all records, minimizing data transfer. Custom JPQL queries handle NULL end dates efficiently (active = endDate IS NULL OR endDate > currentDate).

**Data Integrity**: Soft deletion approach - deleting clients preserves contract history by setting end dates to current date and nullifying client references. updateDate field tracks modifications internally without API exposure.

**RESTful Design**: Follows REST principles with proper HTTP methods (GET/POST/PUT/DELETE), resource-based URLs, JSON format, appropriate status codes via ResponseEntity, and ISO 8601 date format (yyyy-MM-dd).

## Proof of Functionality

### Validation
✅ **Phone Numbers**: Validated with regex pattern `^\+?[0-9. ()-]{7,25}$` supporting international formats  
✅ **Emails**: Validated using @Email annotation with proper format checking  
✅ **Dates**: Birthdate validated with @Past (must be in the past), contract dates validated for logical consistency  
✅ **Numbers**: Contract costAmount validated with @DecimalMin to ensure positive values  
✅ **Custom Validation**: @ValidContractDates ensures end date is after or equal to start date

### Business Logic
✅ **Client Deletion**: `endContractsAndDeleteClient()` method updates all contract end dates to current date before deletion  
✅ **Update Restrictions**: Person birthdate and Company identifier are explicitly excluded from update operations  
✅ **Active Contracts**: Custom JPQL queries filter contracts where `endDate IS NULL OR endDate > currentDate`  
✅ **Auto-Updates**: Contract cost updates automatically set updateDate to current date  
✅ **Default Values**: Contract startDate defaults to current date if not provided  
✅ **updateDate Not Exposed**: @JsonIgnore annotation ensures updateDate is never returned in API responses

### Performance
✅ **Optimized Sum Query**: Uses database aggregation `SELECT SUM(c.costAmount)` instead of application-level calculation  
✅ **Single Query**: Returns result in one database call without fetching all contract objects  
✅ **Indexed Queries**: JPA automatically indexes foreign keys and primary keys for efficient lookups

### Data Persistence
✅ **PostgreSQL Database**: Production-ready relational database with ACID compliance  
✅ **Transaction Management**: @Transactional annotations ensure data consistency  
✅ **Relationship Management**: Proper cascade and orphan removal handling for related entities  
✅ **Survives Restarts**: Data persists across application restarts using PostgreSQL

### API Standards
✅ **RESTful**: Resource-based URLs, proper HTTP methods, stateless design  
✅ **JSON Format**: Automatic serialization/deserialization via Jackson  
✅ **ISO 8601 Dates**: LocalDate fields automatically formatted as yyyy-MM-dd  
✅ **Validation Feedback**: Meaningful error messages returned for validation failures