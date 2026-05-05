# Library Management Module - Spring Boot + Thymeleaf + PostgreSQL

This project includes the following fully wired pages:

1. Landing Page / Reporting Dashboard
2. Author Setup
3. Category Setup
4. Book Setup
5. Member Setup
6. Rent A Book
7. Return A Book

## Tech Stack
- Java 17
- Spring Boot 3
- Thymeleaf
- Spring Data JPA
- PostgreSQL
- Lombok

## Database Setup
Create a PostgreSQL database named:

```sql
CREATE DATABASE library_db;
```

Default database settings are in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

Update username/password as needed.

## Run Steps
1. Open the project in IntelliJ IDEA or STS.
2. Make sure Lombok plugin is enabled in your IDE.
3. Make sure PostgreSQL is running.
4. Build and run the application.
5. Open:

```text
http://localhost:8080
```

## Module Notes
- `tbl_book_author` is generated automatically using JPA `@ManyToMany`.
- Rent flow decreases stock count.
- Return flow increases stock count and closes the active transaction.
- Sidebar is implemented as a Thymeleaf fragment.
- Flash success/error messages are also kept as a reusable fragment.

## Important
The environment here did not have Maven installed, so I could not run a final compile in-container. The source structure and wiring have been prepared carefully for direct import into your IDE.
