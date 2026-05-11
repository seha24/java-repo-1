package com.seha.multithreading;

public class ThreadIdNameDemo {

    public static void main(String[] args) {

        Thread thread1 = new Thread();
        Thread thread2 = new Thread();
        Thread thread3 = new Thread();

        thread3.setName("thread3");

        System.out.println("thread1, id is: " + thread1.threadId() + ", name is: " + thread1.getName());
        System.out.println("thread2, id is: " + thread2.threadId() + ", name is: " + thread2.getName());
        System.out.println("thread3, id is: " + thread3.threadId() + ", name is: " + thread3.getName());





    }

}
