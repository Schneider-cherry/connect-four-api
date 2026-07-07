# Connect Four — GameStudio

A Connect Four game against a computer opponent, built as a Spring Boot application with three ways to play:

- **Web UI** — server-rendered Thymeleaf pages with [htmx](https://htmx.org) for smooth, no-reload moves
- **REST API** — JSON endpoints for scores, ratings, and comments (with Swagger UI)
- **Console client** — a terminal UI that talks to the server through the REST API

Player scores (fewest moves to win), 1–5 star ratings, and comments are persisted in PostgreSQL.

## Demo videos

- [Gameplay](https://youtu.be/ZR4WP3CoVgs) *(recommended at 1.5–2× speed)*
- [Console client](https://youtu.be/pAyqLuvLoVc)
- [Final presentation](https://youtu.be/IIITZXg5vXc)

## Tech stack

| Layer | Technology |
|---|---|
| Language | Java 21 (LTS) |
| Framework | Spring Boot 3.5 (Web MVC, Validation) |
| Persistence | Spring Data JPA / Hibernate, plain JDBC implementations, PostgreSQL (H2 in-memory for tests) |
| Frontend | Thymeleaf + htmx, SVG board assets |
| API docs | springdoc-openapi (Swagger UI) |
| Build | Maven (wrapper included) |
| Tests | JUnit 5 |

## How to run

Prerequisites: **JDK 21** and a running **PostgreSQL** instance (or use the defaults below against a local one).

```bash
# configure the database (defaults: localhost:5432/gamestudio, user postgres)
export DB_URL=jdbc:postgresql://localhost:5432/gamestudio
export DB_USERNAME=postgres
export DB_PASSWORD=yourpassword

# start the server (web UI + REST API)
./mvnw spring-boot:run
```

- Game: <http://localhost:8080/> — log in with any username and the demo password `heslo`, or play as a guest
- Swagger UI: <http://localhost:8080/swagger-ui.html>

Run the console client against a running server:

```bash
./mvnw spring-boot:run -Dspring-boot.run.main-class=sk.tuke.gamestudio.SpringClient
```

Run the tests (no database needed — they use in-memory H2):

```bash
./mvnw test
```

## REST API

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/comments/{game}` | List comments for a game (newest first) |
| `POST` | `/api/comments` | Add a comment → `201` |
| `DELETE` | `/api/comments` | Delete all comments → `204` |
| `GET` | `/api/ratings/average/{game}` | Average rating of a game |
| `GET` | `/api/ratings/{game}/{player}` | A player's latest rating of a game |
| `POST` | `/api/ratings` | Set a player's rating (1–5) → `201` |
| `DELETE` | `/api/ratings` | Delete all ratings → `204` |
| `GET` | `/api/scores/{game}` | Best scores (fewest moves per player) |
| `POST` | `/api/scores` | Add a score → `201` |
| `DELETE` | `/api/scores` | Delete all scores → `204` |

Invalid request bodies return `400` with a JSON map of field errors.

## Database schema

Tables are created automatically on first run (`ddl-auto=update`); the same schema is in [`src/test/resources/schema.sql`](src/test/resources/schema.sql).

```mermaid
erDiagram
    COMMENT {
        int ident PK
        varchar player
        varchar game
        varchar comment
        timestamp commented_at
        int rating
    }
    RATING {
        int ident PK
        varchar player
        varchar game
        int rating
        timestamp played_at
    }
    STEP_COUNTER {
        int ident PK
        varchar player
        varchar game
        int counter
        timestamp played_at
    }
```

## Architecture

- `game/connectfour/core` — framework-free game logic: board (`Field`), rules, and the bot opponent
- `service` — `CommentService`, `RatingService`, `StepCounterService` interfaces, each with three interchangeable implementations: **JPA** (used by the server), **JDBC**, and a **REST client** (used by the console client)
- `server` — Spring Boot web entry point, MVC controllers, session state, and the REST controllers
- `entity` — JPA entities shared by all service implementations

![Class diagram](docs/connect-four-class-diagram.png)

## Author

Vasyl Mokrianyn — Technical University of Košice (TUKE)
