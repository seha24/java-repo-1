package com.seha.multithreading;

public class SumOfIntsDemo {

    public static void main(String[] args) {

        Long startTime1 = System.currentTimeMillis();
        long result1 = 0;
        for (long i = 0; i <= Integer.MAX_VALUE; i++) {
            result1 += i;
        }
        Long endTime1 = System.currentTimeMillis();
        System.out.println("total time execution is:\t" + (endTime1 - startTime1));
        System.out.println(result1);

    }

}

