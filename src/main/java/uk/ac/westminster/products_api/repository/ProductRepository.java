package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    Product addProduct(Product product);

    void deleteProduct(Long id);


}
