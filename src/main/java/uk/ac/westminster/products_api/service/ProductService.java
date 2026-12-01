package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFound;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.getAllProducts();
    }
    public Product addProduct(Product product) {
        return repository.addProduct(product);
    }

    public Product getProductById(Long id) {
        return repository.getProductById(id).orElseThrow(()->new ProductNotFound(id));

    }

    public void deleteProduct(Long id) {
        getProductById(id);
        repository.deleteProduct(id);

    }
    public List<Product> findByName(String name) {
        return repository.getAllProducts().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.getAllProducts()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }






}
