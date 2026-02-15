# Query API

A Spring Boot application for querying and managing USSD CDR (Call Detail Records) data.

## Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17** or higher
- **Maven 3.6+** (or use the included Maven wrapper)
- **Docker** and **Docker Compose**
- **PostgreSQL** (via Docker)

## Tech Stack

- **Spring Boot 3.5.10**
- **Spring Data JPA**
- **PostgreSQL 15**
- **Lombok**
- **Maven**

## Getting Started

### 1. Configure Environment Variables

The application uses environment variables defined in the `.env` file at the root of the project. This file includes:

```properties
PORT=8083
POSTGRES_USER=postgres
POSTGRES_PASSWORD=simple
POSTGRES_DB=jdbc:postgresql://localhost:5434/ussd
```

> **Note:** The `.env` file is already configured. Modify these values if needed for your environment.

### 2. Start the Database (Docker Compose)

The PostgreSQL database runs in a Docker container. The `docker-compose.yml` file is located in the sibling directory `../file-loader/`.

**Option A: Run from the file-loader directory**

```bash
cd ../file-loader
docker-compose up -d
```

**Option B: Run from the query-api directory**

```bash
docker-compose -f ../file-loader/docker-compose.yml up -d
```

This will start a PostgreSQL container with the following configuration:
- **Container name:** `paicore_db`
- **Port:** `5434:5432` (host:container)
- **Database:** `ussd`
- **User:** From `POSTGRES_USER` environment variable
- **Password:** From `POSTGRES_PASSWORD` environment variable

**Verify the database is running:**

```bash
docker ps
```

You should see the `paicore_db` container running.

**Stop the database:**

```bash
cd ../file-loader
docker-compose down
```

### 3. Run the Spring Boot Application

#### Using Maven Wrapper (Recommended)

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**Linux/Mac:**

```bash
./mvnw spring-boot:run
```

#### Using Maven

```bash
mvn spring-boot:run
```

#### Running the JAR directly

First, build the application:

```bash
.\mvnw.cmd clean package
```

Then run the generated JAR:

```bash
java -jar target/query-api-0.0.1-SNAPSHOT.jar
```

### 4. Verify the Application

Once the application starts successfully, you should see output similar to:

```
Started QueryApiApplication in X.XXX seconds
```

The application will be running on:
- **Default port:** `8083` (as configured in `.env`)
- **Access URL:** `http://localhost:8083`

## Project Structure

```
query-api/
├── src/
│   ├── main/
│   │   ├── java/           # Java source files
│   │   └── resources/
│   │       ├── application.properties  # Application configuration
│   │       └── db/         # Database migrations/scripts
│   └── test/               # Test files
├── target/                 # Compiled files (generated)
├── .env                    # Environment variables
├── pom.xml                 # Maven dependencies
├── mvnw                    # Maven wrapper (Unix)
├── mvnw.cmd                # Maven wrapper (Windows)
└── README.md               # This file
```

## Configuration

The application uses the following configuration sources:

1. **`.env` file** - Environment-specific variables
2. **`application.properties`** - Spring Boot configuration

### Database Configuration

```properties
spring.datasource.url=${POSTGRES_DB}
spring.datasource.username=${POSTGRES_USER}
spring.datasource.password=${POSTGRES_PASSWORD}
spring.jpa.hibernate.ddl-auto=validate
```

The application uses **Hibernate validation mode**, which means the database schema must already exist. Ensure your database migrations or schema setup is complete before running the application.

## Common Issues

### Database Connection Errors

If you encounter database connection errors:

1. Ensure Docker is running: `docker ps`
2. Verify the PostgreSQL container is up: `docker logs paicore_db`
3. Check that port `5434` is not being used by another process
4. Verify environment variables in `.env` match the database credentials

### Port Already in Use

If port `8083` is already in use, you can change it by:

1. Editing the `PORT` variable in `.env`
2. Or overriding it when running: `PORT=8084 ./mvnw spring-boot:run`

## Development

### Running Tests

```bash
.\mvnw.cmd test
```

### Building for Production

```bash
.\mvnw.cmd clean package -DskipTests
```

The production-ready JAR will be in `target/query-api-0.0.1-SNAPSHOT.jar`.

## Quick Start Summary

```bash
# 1. Start the database
cd ../file-loader && docker-compose up -d && cd ../query-api

# 2. Run the application
.\mvnw.cmd spring-boot:run

# 3. Access the application
# http://localhost:8083
```

## License

This project is a demo application for Spring Boot.
