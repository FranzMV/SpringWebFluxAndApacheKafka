package org.fran.springwebfluxkafka.service;

import org.fran.springwebfluxkafka.model.Product;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    Product getProductById(Long id);
    void saveProduct(Product product);
    Product deleteProduct(Long id);
    Product updateProduct(Long id, BigDecimal price);
}
