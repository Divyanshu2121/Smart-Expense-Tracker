# AI Assistance Notes

This is an honest record of the assistance used while producing this submission.

## AI-assisted work

AI was used to help scaffold and review the project: Maven configuration, Spring Boot classes, DTOs, validation annotations, the controller, repository, service, exception handler, OpenAPI configuration, tests, and this documentation. It also proposed initial endpoint names, test cases, and examples.

## Manually reviewed and improved

The generated work was reviewed for the assignment requirements and adjusted in the following ways:

- Kept the required root-level `tests/` layout and explicitly configured Maven to compile it.
- Used `BigDecimal`, not `double` or `float`, for all monetary values.
- Kept the API versioned under `/api/v1` and returned a `Location` header for creates.
- Added monetary precision validation (`12` whole digits and `2` fractional digits) and positive ID validation.
- Made the in-memory repository thread-safe using `ConcurrentHashMap` and `AtomicLong`.
- Made repository reads and writes defensive by storing and returning copies, preventing accidental mutation of internal state.
- Changed deletion to one `deleteById` operation returning a boolean, removing a check-then-delete race.
- Added test coverage for missing data, empty results, summary totals, validation failures, case-insensitive categories, ordering, defensive copies, and deletion failure.
- Used a global error response format to avoid exposing implementation details to API clients.

## AI suggestions rejected

- **Using `double` for amounts:** rejected because binary floating point produces incorrect monetary totals. `BigDecimal` is appropriate here.
- **Putting business logic in the controller:** rejected to keep HTTP concerns separate from application logic and make unit testing straightforward.
- **Using a static mutable list for storage:** rejected because it is not safe under concurrent requests and makes ID generation/error-prone state management weaker.
- **Returning repository-owned `Expense` instances directly:** rejected because callers could mutate an object after reading or saving it and silently change repository state.
- **Checking existence before deleting:** rejected because two concurrent requests could interleave between the check and delete. A single boolean-returning delete is safer.
- **Adding a database or ORM:** rejected because the assignment explicitly permits in-memory storage and does not require persistence across restarts.
- **Adding Lombok:** rejected to keep the take-home easy to inspect without annotation-generated code or an additional dependency.

AI assistance was treated as a drafting and review aid; the final design decisions and code review were performed against the stated assignment requirements.