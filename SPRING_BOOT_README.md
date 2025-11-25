# Spring Boot Application Setup

This Spring Boot application provides a REST API for managing paper lists with JPA and automatic database creation.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Features

- **JPA/Hibernate**: Automatic database schema creation
- **H2 Database**: In-memory database for development (auto-created)
- **REST API**: Full CRUD operations for papers
- **Auto Database Creation**: Database and tables are created automatically on startup

## Configuration

The application is configured to use H2 in-memory database by default. The database and tables are automatically created when the application starts.

Configuration file: `src/main/resources/application.properties`

### Current Settings:
- Database: H2 (in-memory)
- Auto DDL: `create-drop` (creates tables on startup, drops on shutdown)
- H2 Console: Enabled at `http://localhost:8080/h2-console`
- Server Port: 8080

### To Use MySQL or PostgreSQL:

Uncomment the corresponding lines in `application.properties` and update the connection details.

## Running the Application

### Using Maven:
```bash
mvn spring-boot:run
```

### Using Java:
```bash
mvn clean package
java -jar target/paperlists-1.0.0.jar
```

## API Endpoints

Base URL: `http://localhost:8080/api/papers`

- `GET /api/papers` - Get all papers
- `GET /api/papers/{id}` - Get paper by ID
- `POST /api/papers` - Create a new paper
- `PUT /api/papers/{id}` - Update a paper
- `DELETE /api/papers/{id}` - Delete a paper
- `GET /api/papers/conference/{conference}` - Get papers by conference
- `GET /api/papers/year/{year}` - Get papers by year
- `GET /api/papers/search?keyword={keyword}` - Search papers by title

## Example API Usage

### Create a Paper:
```bash
curl -X POST http://localhost:8080/api/papers \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Example Paper",
    "authors": "John Doe, Jane Smith",
    "conference": "ICLR",
    "year": "2024",
    "abstractText": "This is an example abstract",
    "url": "https://example.com/paper"
  }'
```

### Get All Papers:
```bash
curl http://localhost:8080/api/papers
```

### Search Papers:
```bash
curl http://localhost:8080/api/papers/search?keyword=example
```

## H2 Database Console

Access the H2 console at: `http://localhost:8080/h2-console`

Connection details:
- JDBC URL: `jdbc:h2:mem:paperlistsdb`
- Username: `sa`
- Password: (leave empty)

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/paperlists/
│   │       ├── PaperListsApplication.java    # Main application class
│   │       ├── controller/
│   │       │   └── PaperController.java      # REST controller
│   │       ├── entity/
│   │       │   └── Paper.java                # JPA entity
│   │       └── repository/
│   │           └── PaperRepository.java      # JPA repository
│   └── resources/
│       └── application.properties            # Configuration
```

## Notes

- The database is automatically created on application startup
- Tables are created based on JPA entities
- For production, consider changing `spring.jpa.hibernate.ddl-auto` to `update` or `validate`
- H2 database data is lost when the application stops (in-memory mode)

