package com.seha.multithreading;

public class CurrentThreadDemo {

    public static void main(String[] args) {

        Thread thread1 = Thread.currentThread();
        System.out.println("thread1, id is: " + thread1.threadId() + ", name is: " + thread1.getName());




    }


}
