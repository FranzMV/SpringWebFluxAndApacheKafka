package org.fran.springwebfluxkafka.controllers;

import org.fran.springwebfluxkafka.model.Product;
import org.fran.springwebfluxkafka.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import static org.fran.springwebfluxkafka.constants.Constants.*;

@CrossOrigin(origins = "*")
@RestController
public class ProductController {


    @Autowired
    private ProductService productService;


    @RequestMapping(value = ALL_PRODUCTS_PATH, method = RequestMethod.GET)
    public ResponseEntity<Flux<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    @RequestMapping(value = BY_CATEGORY_PATH, method = RequestMethod.GET)
    public ResponseEntity<Flux<Product>> getProductsByCategory(@RequestParam("category") String category) {
        return new ResponseEntity<>(productService.getProductsByCategory(category), HttpStatus.OK);
    }

    @RequestMapping(value = BY_PRODUCT_PATH, method = RequestMethod.GET)
    public ResponseEntity<Mono<Product>> getProductById(@RequestParam("id") Long id) {
        return new ResponseEntity<>(productService.getProductById(id), HttpStatus.OK);
    }

    @RequestMapping(method= RequestMethod.POST, value = SAVE_PRODUCT_PATH, consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Mono<Void>> saveProduct(@RequestBody Product product){
        product.setNew(true);
        return new ResponseEntity<>(productService.saveProduct(product), HttpStatus.CREATED);
    }

    @RequestMapping(method= RequestMethod.DELETE, value = DELETE_PRODUCT_PATH)
    public Mono<ResponseEntity<Product>> deleteProduct(@RequestParam("id") Long id){
        return productService.deleteProduct(id)
                .map(p-> new ResponseEntity<>(p, HttpStatus.OK))
                .switchIfEmpty(Mono.just(new ResponseEntity<>(HttpStatus.NOT_FOUND)));
    }

    @RequestMapping(method= RequestMethod.PUT, value = UPDATE_PRODUCT_PATH)
    public Mono<ResponseEntity<Product>> updateProduct(@RequestParam("id") Long id, @RequestParam("price") String price){
        return productService.updateProduct(id, new BigDecimal(price))
                .map(p-> new ResponseEntity<>(p, HttpStatus.OK))
                .switchIfEmpty(Mono.just(new ResponseEntity<>(HttpStatus.NOT_FOUND)));
    }
}
