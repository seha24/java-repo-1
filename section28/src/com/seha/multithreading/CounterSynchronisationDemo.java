package com.seha.multithreading;

public class CounterSynchronisationDemo {

    public static void main(String[] args) throws InterruptedException {

        Counter counter1 = new Counter();

        Runnable runnable1 = () -> {
            for (int i = 0; i < 1000; i++) {
                counter1.incrementAndSynchronised();
            }
        };

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable1);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Synchronized count value:\t" + counter1.getCount());
    }

}
