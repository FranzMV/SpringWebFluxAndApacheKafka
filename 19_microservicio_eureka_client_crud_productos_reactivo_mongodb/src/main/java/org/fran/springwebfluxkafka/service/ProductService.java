package org.fran.springwebfluxkafka.service;

import org.fran.springwebfluxkafka.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface ProductService {

    /**
     *     List<Product> getAllProducts();
     *     List<Product> getProductsByCategory(String category);
     *     Product getProductById(Long id);
     *     void saveProduct(Product product);
     *     Product deleteProduct(Long id);
     *     Product updateProduct(Long id, BigDecimal price);
     */

    Flux<Product> getAllProducts();
    Flux<Product> getProductsByCategory(String category);
    Mono<Product> getProductById(Long id);
    Mono<Void> saveProduct(Product product);
    Mono<Product> deleteProduct(Long id);
    Mono<Product> updateProduct(Long id, BigDecimal price);
}
