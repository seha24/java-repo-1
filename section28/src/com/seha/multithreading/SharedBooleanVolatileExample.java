package com.seha.multithreading;

public class SharedBooleanVolatileExample {

    public static void main(String[] args) throws InterruptedException {

        SharedBooleanResource sharedBooleanResource1 = new SharedBooleanResource();

        Thread thread1 = new Thread(() -> {
            sharedBooleanResource1.doWork();
        });

        Thread thread2 = new Thread(() -> {
            try {
                Thread.sleep(2000);
                sharedBooleanResource1.setFlag();

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();


    }

}
