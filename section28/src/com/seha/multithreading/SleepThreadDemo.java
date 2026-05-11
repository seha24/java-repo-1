package com.seha.multithreading;

public class SleepThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        long startTime1 = System.currentTimeMillis();

        for (int i = 0; i < 5; i++) {

            System.out.println("(main thread) " + i);
            Thread.sleep(1000);
        }

        long endTime1 = System.currentTimeMillis();
        System.out.println("execution time took: " + (endTime1 - startTime1));

    }

}
