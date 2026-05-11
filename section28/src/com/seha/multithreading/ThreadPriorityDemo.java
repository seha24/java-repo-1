package com.seha.multithreading;

public class ThreadPriorityDemo {


    public static void main(String[] args) {

        Thread thread1 = new Thread(new PriorityExample("thread1"));
        Thread thread2 = new Thread(new PriorityExample("thread2"));
        Thread thread3 = new Thread(new PriorityExample("thread3"));

        thread1.setPriority(Thread.MIN_PRIORITY);   //1
        thread2.setPriority(Thread.NORM_PRIORITY);  //5
        thread3.setPriority(Thread.MAX_PRIORITY);   //10

        thread1.start();
        thread2.start();
        thread3.start();


        try {
            thread1.join();
            thread2.join();
            thread3.join();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("main thread ended!");

    }
}
