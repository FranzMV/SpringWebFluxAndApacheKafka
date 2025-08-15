package org.fran.springwebfluxkafka.model;

import java.math.BigDecimal;

public class Element {

    private String name;
    private String category;
    private BigDecimal price;
    private String storeName;

    public Element  () {}


    public Element(String name, String category, BigDecimal price, String storeName) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.storeName = storeName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    @Override
    public String toString() {
        return "Element{" +
                "name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", storeName='" + storeName + '\'' +
                '}';
    }
}
