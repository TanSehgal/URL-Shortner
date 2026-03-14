# Java URL Shortener (Spring Boot)

A working URL shortener project using Java Spring Boot for both backend and static frontend.

## Features
- Create short URLs
- Optional custom short code
- Redirect short URL to original URL
- Recent links list
- Click count tracking
- Long URLs wrap inside the card properly
- Preloaded working short URL: `http://localhost:8080/google`

## Requirements
- Java 17+
- Maven

## Run the project
```bash
mvn spring-boot:run
```

Then open:
```text
http://localhost:8080
```

## H2 database console
```text
http://localhost:8080/h2-console
```
Use JDBC URL:
```text
jdbc:h2:file:./data/urlshortenerdb
```
Username: `sa`
Password: blank

## Project structure
- `controller` -> REST + redirect endpoints
- `service` -> business logic
- `repository` -> database access
- `model` -> JPA entity
- `static` -> frontend HTML/CSS/JS
