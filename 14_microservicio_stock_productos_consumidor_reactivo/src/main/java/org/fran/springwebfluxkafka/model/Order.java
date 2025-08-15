package org.fran.springwebfluxkafka.model;

public class Order {

    private Long id;
    private String name;
    private int units;
    private String address;

    public Order() {
    }

    public Order(Long id, String name, int units, String address) {
        this.id = id;
        this.name = name;
        this.units = units;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getUnits() {
        return units;
    }

    public void setUnits(int units) {
        this.units = units;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", units=" + units +
                ", address='" + address + '\'' +
                '}';
    }
}
