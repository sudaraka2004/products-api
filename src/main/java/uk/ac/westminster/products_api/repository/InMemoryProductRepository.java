package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryProductRepository() {
        addProduct(new DigitalProduct(null, "Clean Code (E-book)", 29.99,
                "/downloads/clean-code.pdf", 4.2));
        addProduct(new PhysicalProduct(null, "27-inch Monitor", 249.99,
                5.4, "61cm x 41cm x 18cm"));
    }


    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Product addProduct(Product product) {
        if(product.getId()==null) {
            product.setId(nextId++);
        }
        store.put(product.getId(),product);

        return product;
    }

    @Override
    public void deleteProduct(Long id) {
        store.remove(id);

    }
}
