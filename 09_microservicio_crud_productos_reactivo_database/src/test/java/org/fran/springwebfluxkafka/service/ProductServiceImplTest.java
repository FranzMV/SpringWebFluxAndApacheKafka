package org.fran.springwebfluxkafka.service;

import org.fran.springwebfluxkafka.data.StaticData;
import org.fran.springwebfluxkafka.model.Product;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProductServiceImplTest {

    @Autowired
    private ProductService productService;


    @Test
    @Order(1)
    @Tag("ProductServiceTest")
    @DisplayName("TEST 1: Obtener todos los productos")
    void getAllProductTest() {

        int expectedSize = StaticData.getProducts().size();

        StepVerifier.create(productService.getAllProducts())
                .expectNextCount(expectedSize)
                .verifyComplete();
    }

    @Test
    @Order(2)
    @Tag("ProductServiceTest")
    @DisplayName("TEST 2: Obtener productos por categoría")
    void getProductsByCategoryTest() {

        String categoryExpected = "Alimentación";

        StepVerifier.create(productService.getProductsByCategory(categoryExpected))
                .expectNextMatches(product -> product.getName().equals("Azucar"))
                .expectNextMatches(product -> product.getName().equals("Leche"))
                .expectNextMatches(product -> product.getName().equals("Huevos"))
                .expectNextCount(0)
                .verifyComplete();
    }

    @Test
    @Order(3)
    @Tag("ProductServiceTest")
    @DisplayName("TEST 3: Obtener producto por id")
    void getProductByIdTest() {

        Long idExpected = 100L;
        String nameExpected = "Azucar";
        String categoryExpected = "Alimentación";
        BigDecimal priceExpected = new BigDecimal("1.10");
        Long stockExpected = 20L;

        StepVerifier.create(productService.getProductById(idExpected))
                .expectNextMatches(product -> product.getName().equals(nameExpected) &&
                        product.getCategory().equals(categoryExpected) &&
                        product.getPrice().equals(priceExpected) &&
                        product.getStock().equals(stockExpected)
                )
                .verifyComplete();
    }

    @Test
    @Order(4)
    @Tag("ProductServiceTest")
    @DisplayName("TEST 4: Guardar producto")
    void saveProductTest() {
        Product product = new Product(108L, "Café", new BigDecimal("2.50"), "Alimentación", 10L, true);

        StepVerifier.create(productService.saveProduct(product))
                .expectComplete()
                .verify();
    }

    @Test
    @Order(5)
    @Tag("ProductServiceTest")
    @DisplayName("TEST 5: Eliminar producto")
    void deleteProductTest() {

        Long idExpected = 103L;
        String nameExpected = "Mesa";

        StepVerifier.create(productService.deleteProduct(idExpected))
                .expectNextMatches(product -> product.getName().equals(nameExpected))
                .verifyComplete();
    }

    @Test
    @Order(6)
    @Tag("ProductServiceTest")
    @DisplayName("TEST 6: Actualizar producto")
    void updateProductTest() {

        Long idExpected = 104L;
        BigDecimal priceExpected = new BigDecimal("700.00");

        StepVerifier.create(productService.updateProduct(idExpected, priceExpected))
                .expectNextMatches(product -> product.getPrice().equals(priceExpected))
                .verifyComplete();
    }
}