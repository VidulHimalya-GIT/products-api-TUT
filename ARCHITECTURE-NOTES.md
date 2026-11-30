> AI-drafted (Claude, 2026-11-30). Rewrite in your own words before any of this goes into a report.

# Architecture notes (Tutorial 9)

## Layer audit

- A: Pass. No controller references a repository.
- B: Pass. No service uses `ResponseEntity`, `HttpStatus` or `org.springframework.http`.
- C: Fixed. `CustomerController` built the sample customer itself; this moved to `CustomerService.getById`.
- D: Pass. `ProductService` throws `ProductNotFoundException` and `GlobalExceptionHandler` turns it into 404.
- E: Pass. `ProductService` depends on the `ProductRepository` interface.
- F: Pass. Constructor injection is used and `src/main/java` has no field `@Autowired` or `new` on a service or repository.
- G: Pass. Every field in a controller or service is a final collaborator; the repository's `store` and `nextId` are its data.

## Architecture rationale

### 1. Architecture

The application uses three layers. `ProductController` handles HTTP requests, `ProductService` holds the business rules and `InMemoryProductRepository` stores the products behind the `ProductRepository` interface.

### 2. Quality

`ProductService` depends only on the `ProductRepository` interface, so coupling between the business rules and storage is low. Each class has one responsibility, and error responses are built in one place, `GlobalExceptionHandler`.

### 3. Evidence

The sequence diagram in `docs/diagrams/post-sequence.md` shows a request passing through each layer in turn. `ProductServiceTest` replaces the repository with a Mockito mock, and the class diagram in `docs/diagrams/class-diagram.md` shows the service pointing at the interface.

### 4. Trade-off

Storage is in memory by design, which keeps the project focused on object-oriented design. The cost is that data is lost on restart, cannot be shared between instances and uses a `HashMap` that is not safe for concurrent writes. A database would require a new `ProductRepository` implementation and its configuration.

## Self-audit (LO1 to LO5)

| LO | Status | Evidence |
| --- | --- | --- |
| LO1 | Done | `Product`, `DigitalProduct`, `PhysicalProduct`, `Discountable` |
| LO2 | Not sure | 201, 204 and 404 are set; the handler uses `@ControllerAdvice`, not `@RestControllerAdvice` |
| LO3 | Missing | Layers and mocked tests exist; no `@WebMvcTest` yet |
| LO4 | Missing | Rationale and testing notes are drafts; no sustainability or ethics points |
| LO5 | Missing | Diagrams exist; no Swagger screenshots or AI-use notes |

## Still to do

- [ ] Add one `@WebMvcTest` for `ProductController`. Date:
- [ ] Save Swagger screenshots in `docs/images`. Date:
- [ ] Rewrite these notes and record AI use. Date:
