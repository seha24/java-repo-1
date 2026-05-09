package com.seha.streams;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ParallelStreamDemo {

    public static void main(String[] args) {

        //Stream<Integer> stream1 = Stream.iterate(1, n-> n + 1).limit(100);
        Stream<Integer> stream1 = Stream.iterate(1, n-> n + 1).limit(100).parallel();

        long startTime1 = System.currentTimeMillis();
        System.out.println(
                stream1.map(n ->
        {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            return n * 2;
        }).collect(Collectors.toList())
        );
        long endTime1 = System.currentTimeMillis();
        System.out.println("execution time:\t:" + (endTime1 - startTime1));







    }

}
