> AI-drafted (Claude, 2026-11-30). Rewrite in your own words before any of this goes into a report.

# Design notes (Tutorial 7)

Modularity is applied through the Repository pattern, as `ProductService` holds the business rules while `Repositories/InMemoryProductRepository.java` holds the product data behind the `ProductRepository` interface.

For testability, `ProductService` receives the repository through its constructor, so a test can create it with a fake `ProductRepository` without starting Spring.

A move to a database would require a new class that implements `ProductRepository`, while `ProductService` and `ProductController` would remain unchanged.
