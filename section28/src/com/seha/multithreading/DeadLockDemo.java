package com.seha.multithreading;

public class DeadLockDemo {

    public static final String RESOURCE1 = "str1";
    public static final String RESOURCE2 = "str2";

    public static void main(String[] args) {

        Thread thread1 = new Thread(()->{
            //synchronized (RESOURCE1){ //deadlock
            synchronized (RESOURCE1){
                System.out.println("thread1 locked resource RESOURCE1");

                //synchronized (RESOURCE2){
                synchronized (RESOURCE2){
                    System.out.println("thread1 locked resource RESOURCE2");
                }
            }
        });

        Thread thread2 = new Thread(()->{
            //synchronized (RESOURCE2){
            synchronized (RESOURCE1){
                System.out.println("thread2 locked resource RESOURCE2");

                //synchronized (RESOURCE1){
                synchronized (RESOURCE2){
                    System.out.println("thread2 locked resource RESOURCE1");
                }
            }
        });


        thread1.start();
        thread2.start();

    }

}
