package org.fran.springwebfluxkafka.data;

import org.fran.springwebfluxkafka.model.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StaticData {

    private static List<Product> products =  new ArrayList<>(Arrays.asList(
            new Product(200L,"Pan",         new BigDecimal("1.15"),  "Alimentación",10L),
            new Product(201L,"Aceite",      new BigDecimal("10.50"),  "Alimentación",30L),
            new Product(202L,"Suavizante",  new BigDecimal("9.10"),  "Limpieza",    20L),
            new Product(203L,"Sofá",        new BigDecimal("190.00"),"Hogar",       2L),
            new Product(204L,"BlueRay",     new BigDecimal("300.00"),"Hogar",       7L),
            new Product(205L,"Sal",         new BigDecimal("0.20"),  "Alimentación",35L),
            new Product(206L,"Escoba",      new BigDecimal("2.10"),  "Limpieza",    25L),
            new Product(207L,"Lejia",       new BigDecimal("0.90"),  "Limpieza",    19L)
    ));

    public static List<Product> getProducts(){
        return products;
    }
}
