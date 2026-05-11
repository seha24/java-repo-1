package com.seha.multithreading;

public class CounterUnSynchronisationDemo {

    public static void main(String[] args) throws InterruptedException {

        Counter counter1 = new Counter();

        Runnable runnable1 = () -> {
            for (int i = 0; i < 1000; i++) {
                counter1.incrementButUnsynchronised();
            }
        };

        Thread thread1 = new Thread(runnable1);
        Thread thread2 = new Thread(runnable1);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("unSynchronized count value:\t" + counter1.getCount());
    }

}
