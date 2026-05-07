package com.seha.lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo {

    public static void main(String[] args) {

        Consumer<String> convertAndDisplay1 = str1 -> System.out.println(str1.toUpperCase());

        Consumer<String> convertAndDisplay2 = str1 ->
        {
            String str2 = str1.toUpperCase();
            System.out.println(str2);
        };


        convertAndDisplay1.accept("Kamino");
        convertAndDisplay2.accept("Mustafar");

        System.out.println("----------------------------------------------");
        Consumer<Integer> squareOf1 = n -> System.out.println( n * n);
        List<Integer> list1 = Arrays.asList(12,3,4,5,7,13,24,6);
        list1.forEach(squareOf1);


        System.out.println("----------------------------------------------");
        Consumer<String> appendInput1 = input1 -> System.out.println("appending... planet: " + input1);
        appendInput1.andThen(convertAndDisplay1).accept("Naboo");

    }

}
