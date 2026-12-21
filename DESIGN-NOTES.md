# Design Notes

- **Modularity:** `ProductController` handles HTTP requests, `ProductService` holds the rules (such as throwing `ProductNotFoundException` for a missing id) and `InMemoryProductRepository` stores the data. The service only knows the `ProductRepository` interface, so each part can change on its own.
- **Testability:** `ProductController` and `ProductService` receive their dependencies through their constructors. A test can create `ProductService` with a fake `ProductRepository` without starting Spring.
- **Swap test:** To use a database, I would write a new class that implements `ProductRepository` and register it as the repository bean in place of `InMemoryProductRepository`. `ProductService` and `ProductController` would not change.
