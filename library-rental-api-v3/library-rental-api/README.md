# Library Rental API

Spring Boot API for renting books from a library.

## Tech stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Flyway
- Swagger / OpenAPI

## How to run

### 1) Start PostgreSQL with Docker

From the project root run:

```bash
docker compose up -d
```

If `docker` is not recognized on Windows, install Docker Desktop first and then reopen the terminal.

### 2) Start the application

Open the project in IntelliJ and run:

`LibraryRentalApiApplication`

### 3) Open Swagger UI

- `http://localhost:8080/swagger-ui.html`

## Main endpoints

### Books

- `GET /api/books`  
  Pagination + sorting + filtering

Supported query params:
- `page`
- `size`
- `sortBy=name|createdAt`
- `sortDirection=asc|desc`
- `a` and `b` for inclusive book id range
- `category`
- `state`
- `authorId`
- `hasAvailableCopies`

Examples:
- `GET /api/books?page=0&size=5`
- `GET /api/books?page=0&size=5&sortBy=name&sortDirection=asc`
- `GET /api/books?category=CLASSICS&state=GOOD`
- `GET /api/books?authorId=2&hasAvailableCopies=true`
- `GET /api/books?a=1&b=4`

Other book endpoints:
- `GET /api/books/{id}`
- `POST /api/books`
- `PUT /api/books/{id}`
- `DELETE /api/books/{id}`
- `PATCH /api/books/{id}/rent`

### Projections

- `GET /api/books/projections/short`
- `GET /api/books/projections/detailed`

### Authors

- `GET /api/authors`
- `GET /api/authors/{id}`
- `POST /api/authors`
- `PUT /api/authors/{id}`
- `DELETE /api/authors/{id}`

### Reports

- `GET /api/reports/book-overview`  
  Reads from the database view `vw_book_overview`

- `GET /api/reports/category-statistics`  
  Reads from the materialized view `mv_book_category_stats`

### Activity log

- `GET /api/activities?page=0&size=10`

## Where the new requirements are implemented

### Pagination and search for books
- `web/controller/BookController.java`
- `service/impl/BookServiceImpl.java`
- `repository/specification/BookSpecifications.java`

### Projections
- `model/projection/BookShortProjection.java`
- `model/projection/BookDetailedProjection.java`
- `repository/BookRepository.java`

### EntityGraph
- `repository/BookRepository.java`

### Database view
- `db/migration/V3__add_reporting_views_and_activity_logs.sql`
- `model/domain/BookOverviewView.java`
- `repository/BookOverviewViewRepository.java`
- `web/controller/ReportingController.java`

### Materialized view
- `db/migration/V3__add_reporting_views_and_activity_logs.sql`
- `model/domain/BookCategoryStatisticsView.java`
- `repository/BookCategoryStatisticsViewRepository.java`
- `scheduler/MaterializedViewRefreshScheduler.java`

### Events and listeners
- `event/BookRentedEvent.java`
- `event/BookUnavailableEvent.java`
- `listener/BookRentalEventListener.java`
- `listener/BookUnavailableEventListener.java`

### Activity log
- `model/domain/ActivityLog.java`
- `repository/ActivityLogRepository.java`
- `service/impl/ActivityLogServiceImpl.java`
- `web/controller/ActivityLogController.java`

## Notes

- Renting a book decreases `availableCopies` by 1.
- If `availableCopies` becomes `0`, an additional unavailable-book event is published.
- Activity records are stored in `activity_logs`.
- The materialized view is refreshed periodically with `@Scheduled`.
