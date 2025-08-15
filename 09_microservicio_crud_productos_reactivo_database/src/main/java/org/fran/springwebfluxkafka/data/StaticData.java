package org.fran.springwebfluxkafka.data;

import org.fran.springwebfluxkafka.model.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StaticData {

    private static List<Product> products =  new ArrayList<>(Arrays.asList(
        new Product(100L,"Azucar",      new BigDecimal("1.10"),  "Alimentación",20L, false),
        new Product(101L,"Leche",       new BigDecimal("1.20"),  "Alimentación",15L, false),
        new Product(102L,"Jabón",       new BigDecimal("0.89"),  "Limpieza",    30L, false),
        new Product(103L,"Mesa",        new BigDecimal("125.00"),"Hogar",       4L,  false),
        new Product(104L,"Televisión",  new BigDecimal("650.00"),"Hogar",       10L, false),
        new Product(105L,"Huevos",      new BigDecimal("2.20"),  "Alimentación",30L, false),
        new Product(106L,"Fregona",     new BigDecimal("3.40"),  "Limpieza",    6L,  false),
        new Product(107L,"Detergente",  new BigDecimal("8.70"),  "Limpieza",    12L, false)
    ));

    public static List<Product> getProducts(){
        return products;
    }
}
