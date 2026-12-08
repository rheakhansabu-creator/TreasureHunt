# Treasure Hunt

A web-based treasure hunt game developed using Java, Spring Boot, JDBC and MySQL.

## Features

- Player registration
- Treasure discovery and collection
- Player score tracking
- RESTful API endpoints
- Database-backed game state
- Web-based user interface

## Technology Stack

- Java 21
- Spring Boot
- MySQL
- JDBC
- Maven
- HTML
- Postman

## Architecture

The application uses a layered architecture with REST controllers, Data Access Objects (DAOs) and a MySQL database.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | / | Game interface |
| GET | /api/game/status | Retrieve game status |
| GET | /api/treasures | Retrieve treasures |
| POST | /api/players | Register a player |
| POST | /api/treasures/collect | Collect a treasure |

## How to Run

1. Install Java 21 and MySQL.
2. Import `treasure_hunt_db.sql` into MySQL.
3. Configure the database connection with your local credentials.
4. Navigate to the `demo` directory.
5. Run the application using Maven:

```bash
./mvnw spring-boot:run
```

6. Open `http://localhost:8080` in your browser.

## Concepts Demonstrated

- Object-oriented programming
- REST API development
- Database connectivity
- DAO design pattern
- Backend development
- Relational database management