package com.seha.multithreading;

public class SumOfIntsThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        long result = 0;
        Long startTime1 = System.currentTimeMillis();

        SumThread thread1 = new SumThread(0, Integer.MAX_VALUE/2);
        SumThread thread2 = new SumThread((Integer.MAX_VALUE/2) + 1, Integer.MAX_VALUE);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        result = thread1.getResult() + thread2.getResult();
        Long endTime1 = System.currentTimeMillis();
        System.out.println("total time execution with multiple threads is:\t" + (endTime1 - startTime1));
        System.out.println(result);

    }

}
