package com.seha.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamGroupingByAndPartitioningDemo {

    public static void main(String[] args) {

        List<Product> productList1 = Arrays.asList(
                new Product("Samsung",1500),
                new Product("Apple",1200),
                new Product("BlackBerry", 800),
                new Product("Lenovo",400),
                new Product("Apple Pro Max",1500),
                new Product("OnePlus",1000),
                new Product("Mi",800)
        );


        Map<Integer,List<Product>> map1 = productList1.stream().collect(Collectors.groupingBy(Product::getPrice));
        System.out.println(map1);


        System.out.println("\n");


        Map<Boolean,List<Product>> map2 = productList1
                                            .stream()
                                            .collect(Collectors.partitioningBy(p -> p.getPrice() < 1000));
        System.out.println(map2);

    }

}
