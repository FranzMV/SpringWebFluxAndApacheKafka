package org.fran.springwebfluxkafka.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("deliveries")
public class Delivery {

    @Id
    private Long id;
    @JsonAlias(value = "name")
    private String product;
    private LocalDateTime date;
    private String address;
    private String state;

    public Delivery() {
    }

    public Delivery(Long id, String product, LocalDateTime date, String address, String state) {
        this.id = id;
        this.product = product;
        this.date = date;
        this.address = address;
        this.state = state;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Delivery{" +
                "id=" + id +
                ", product='" + product + '\'' +
                ", date=" + date +
                ", address='" + address + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
