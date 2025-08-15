package org.fran.springwebfluxkafka.controllers;

import org.fran.springwebfluxkafka.model.Product;
import org.fran.springwebfluxkafka.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

import static org.fran.springwebfluxkafka.constants.Constants.*;

@RestController
@RequestMapping(API_PATH)
public class ProductController {

    @Autowired
    private ProductService productService;

    @RequestMapping(method= RequestMethod.GET, value = ALL_PRODUCTS_PATH)
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @RequestMapping(method= RequestMethod.GET, value = BY_CATEGORY_PATH)
    public List<Product> getProductsByCategory(@RequestParam("category") String category){
        return productService.getProductsByCategory(category);
    }
    @RequestMapping(method= RequestMethod.GET, value = BY_PRODUCT_PATH)
    public Product getProductById(@RequestParam("id") Long id){
        return productService.getProductById(id);
    }

    @RequestMapping(method= RequestMethod.PUT, value = SAVE_PRODUCT_PATH)
    public void saveProduct(@RequestBody Product product){
        productService.saveProduct(product);
    }

    @RequestMapping(method= RequestMethod.DELETE, value = DELETE_PRODUCT_PATH)
    public Product deleteProduct(@RequestParam("id") Long id){
        return productService.deleteProduct(id);
    }

    @RequestMapping(method= RequestMethod.PUT, value = UPDATE_PRODUCT_PATH)
    public Product updateProduct(@RequestParam("id") Long id, @RequestParam("price") String price){
        return productService.updateProduct(id, new BigDecimal(price));
    }
}
