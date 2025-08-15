package org.fran.springwebfluxkafka.model;

import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;


@Document(collection  = "products")
public class Product  {

    private Long id;
    private String name;
    private BigDecimal price;
    private String category;
    private Long stock;

    public Product() {
    }

    public Product(Long id, String name, BigDecimal price, String category, Long stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
    }



    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() { return id; }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Long getStock() {
        return stock;
    }

    public void setStock(Long stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", stock=" + stock +
                '}';
    }
}
