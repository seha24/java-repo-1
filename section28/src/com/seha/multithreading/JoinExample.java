package com.seha.multithreading;

public class JoinExample {

    public static void main(String[] args) {

        Thread thread1 = new Thread(JoinExample::runThread1);
        thread1.start();

        try {
            thread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("main thread ended!");
    }


    private static void runThread1(){
        for (int i = 0; i < 5; i++) {
            System.out.println("thread1 - count: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.getStackTrace();
            }
        }

        System.out.println("thread1 ended!");
    }


}

