package com.seha.multithreading;

import java.util.Random;

public class VirtualThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        Random random1 = new Random();

        Runnable runnable1 = ()->{
            double result = random1.nextDouble(1000) * random1.nextDouble(1000);
            System.out.println(result);
        };

        long startTime1 = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {

    /*
            Thread thread = new Thread(runnable1);
            thread.start();
            thread.join();
    */

            //Thread.startVirtualThread(runnable1).join();

            Thread.ofVirtual().start(runnable1).join();
        }

        long endTime1 = System.currentTimeMillis();
        System.out.println("execution time:\t" + (endTime1 - startTime1));

    }

}
