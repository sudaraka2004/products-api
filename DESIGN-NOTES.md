# Design notes

**Modularity:** I applied Dependency Inversion in `ProductService.java`, where the constructor takes the `ProductRepository` interface rather than `InMemoryProductRepository`, so the service depends on a contract and not on how products are stored.

**Testability:** Because `ProductService` and `ProductController` now receive their dependencies through their constructors, I can create them with `new` in a test and pass in a fake `ProductRepository`, which was impossible in Tutorial 3 when the service built its own `ArrayList` and the controller used a private `@Autowired` field.

**The swap test:** Moving to a database would mean adding one new class (for example `JdbcProductRepository implements ProductRepository`) while `ProductService.java` and `ProductController.java` would not change at all, as I saw in Activity 5 when a second repository class needed no edits to either of them.