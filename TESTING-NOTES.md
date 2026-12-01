# Testing Notes

`DigitalProductTest` covers price validation and discount boundary rules (0, 0.20, -0.01 and 0.21), `ProductServiceTest` tests all public service methods, and `InMemoryProductRepositoryTest` tests saving, finding and deleting products.

In `ProductServiceTest`, the `ProductRepository` is mocked to isolate the service from storage, meaning a failing test points to a problem in the service logic rather than the repository implementation.

The coverage report shows 100% line coverage for `ProductService`, 91% for the repository package, 72% for `DigitalProduct`, 28% for `PhysicalProduct`, 14% for controllers and 0% for DTOs, indicating that controller and DTO testing still needs improvement.