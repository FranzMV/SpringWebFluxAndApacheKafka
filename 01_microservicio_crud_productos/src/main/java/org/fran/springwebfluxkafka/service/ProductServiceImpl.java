package org.fran.springwebfluxkafka.service;

import org.fran.springwebfluxkafka.data.StaticData;
import org.fran.springwebfluxkafka.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService{


    /**
     * Get all products
     * @return
     */
    @Override
    public List<Product> getAllProducts() {
        return StaticData.getProducts();
    }

    /**
     * Get products by category
     * @param category String category
     * @return List of products
     */
    @Override
    public List<Product> getProductsByCategory(String category) {
        return StaticData.getProducts()
                .stream()
                .filter(product -> product.getCategory().equals(category))
                .toList();
    }

    /**
     * Get product by id
     * @param id Long id
     * @return Product
     */
    @Override
    public Product getProductById(Long id) {
        return StaticData.getProducts()
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Save product
     * @param product Product
     */
    @Override
    public void saveProduct(Product product) {

        Optional<Product> productAux = StaticData.getProducts()
                .stream()
                .filter(prod -> prod.getId().equals(product.getId()))
                .findFirst();

        if(productAux.isEmpty())
            StaticData.getProducts().add(product);
        else throw new RuntimeException("Product already exists");
    }

    /**
     * Delete product
     * @param id Long id
     * @return Product
     */
    @Override
    public Product deleteProduct(Long id) {
       Optional<Product>  productAux = StaticData.getProducts().stream()
               .filter(product -> product.getId().equals(id))
               .findFirst();

        productAux.ifPresent(StaticData.getProducts()::remove);
        return productAux.orElseThrow(()-> new RuntimeException("Product not found"));
    }

    /**
     * Update product
     * @param id Long id
     * @param price BigDecimal price
     * @return Product
     */
    @Override
    public Product updateProduct(Long id, BigDecimal price) {
        Optional<Product> productAux = StaticData.getProducts()
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();

        if(productAux.isPresent()){
            productAux.get().setPrice(price);
            return productAux.get();
        }else throw new RuntimeException("Product not found");
    }
}
