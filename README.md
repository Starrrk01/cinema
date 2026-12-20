# Cinema — Spring Boot Final Project

## Domain description
A small cinema ticket-booking system.

* **Customer** sees the upcoming schedule, selects screenings, enters a name and buys tickets (one ticket per selected screening).
* **Admin** manages movies and screenings (create / edit / delete) and views all bookings.

Entities: `Movie` **1:N** `Screening`; `Booking` **N:M** `Screening` (join table `booking_screening`).

## Architecture
```
controller  ->  service  ->  repository (interface)  ->  JdbcTemplate  ->  H2
 (Web UI)     (rules,        (JdbcXxxRepository)
              validation,
              exceptions)
```
* Constructor injection everywhere (IoC / DI)
* Entities: encapsulation, `equals`, `hashCode`, `toString`
* Custom exceptions: `NotFoundException`, `ValidationException` + `@ControllerAdvice`
* UI: Thymeleaf

Business rules
* Movie: title and genre required, duration > 0; cannot delete a movie that has screenings
* Screening: movie must exist, start time in the future, price > 0, capacity > 0; capacity cannot go below tickets sold; cannot delete a screening with tickets
* Booking: name required, at least one screening, screening must not have started, screening must not be sold out

## Build & run
Requirements: JDK 17+, Maven 3.8+

```
mvn spring-boot:run
```
Open http://localhost:8080 (H2 console: http://localhost:8080/h2-console, JDBC URL `jdbc:h2:mem:cinema`, user `sa`, empty password).

## Endpoints
| Method | URL | Description |
|---|---|---|
| GET | `/` | Customer: upcoming schedule |
| POST | `/booking` | Customer: buy tickets |
| GET | `/booking/{id}` | Customer: booking confirmation |
| GET | `/admin` | Admin: movies list + add form |
| GET | `/admin/movies/{id}/edit` | Admin: edit movie form |
| POST | `/admin/movies` | Admin: create movie |
| POST | `/admin/movies/{id}` | Admin: update movie |
| POST | `/admin/movies/{id}/delete` | Admin: delete movie |
| GET | `/admin/screenings` | Admin: screenings list + add form |
| GET | `/admin/screenings/{id}/edit` | Admin: edit screening form |
| POST | `/admin/screenings` | Admin: create screening |
| POST | `/admin/screenings/{id}` | Admin: update screening |
| POST | `/admin/screenings/{id}/delete` | Admin: delete screening |
| GET | `/admin/bookings` | Admin: all bookings |

## Files
`src/main/resources/application.properties`, `schema.sql`, `data.sql`

## Repository
GitHub: <https://github.com/Starrrk01/cinema>
