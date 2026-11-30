> AI-drafted (Claude, 2026-11-30). Rewrite in your own words before any of this goes into a report.

# Testing notes (Tutorial 8)

`DigitalProductTest` covers the price and 0 to 20% discount rules, `ProductServiceTest` covers the service methods including both not-found paths, and `InMemoryProductRepositoryTest` covers saving, finding and deleting; the negative price and out-of-range discount checks were added in the same change as these tests.

The repository is mocked in `ProductServiceTest`, so a failure there points to the logic in `ProductService` rather than to storage.

A JaCoCo run with 21 passing tests covered 19 of 19 lines in `ProductService` and 13 of 14 in `InMemoryProductRepository`, while `ProductController`, `GlobalExceptionHandler` and the `PhysicalProduct` discount cap are not directly tested.
