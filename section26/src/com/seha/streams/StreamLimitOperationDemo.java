package com.seha.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class StreamLimitOperationDemo {

    public static void main(String[] args) {

        Stream.generate(new Random()::nextInt)
                .limit(10)
                .map(n -> n * n)
                //.filter(n->n % 2 == 0)
                .forEach(System.out::println);


        System.out.println("----------------------------------");
        ArrayList<Integer> list1 = new ArrayList<>(List.of(1, 2, 0, 4, 5, 6, 8, 9, 10, 12, 14));
        list1.stream().limit(5).forEach(System.out::println);

    }

}
