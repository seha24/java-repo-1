package com.seha.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamCollectingAndThenDemo {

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

        String productName1 = productList1.stream().collect(Collectors.collectingAndThen(
                Collectors.maxBy(Comparator.comparing(Product::getPrice)),
                (optionalWrapperOfProductOrNullOutput) -> optionalWrapperOfProductOrNullOutput.isPresent()
                        ?optionalWrapperOfProductOrNullOutput.get().getName()
                        : "None"

        ));

        System.out.println(productName1);


        System.out.println("-----------------------------------------------------------");
        String productName2 = productList1.stream().collect(Collectors.collectingAndThen(
                Collectors.minBy(Comparator.comparing(Product::getPrice)),
                (product) -> product.isPresent()
                        ? product.get().getName()
                        : "None"

        ));

        System.out.println(productName2);

    }

}
