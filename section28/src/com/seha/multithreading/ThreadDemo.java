package com.seha.multithreading;

public class ThreadDemo {

    public static void main(String[] args) {

        Thread thread1 = new Thread();
        thread1.start();

        Thread thread2 = new Thread(()-> System.out.println("thread2..."));
        thread2.start();


        Runnable runnable1 = ()-> System.out.println("thread3...");
        Thread thread3 = new Thread(runnable1);
        thread3.start();

        System.out.println("main...");


        GreetingsExtendsThread thread4 = new GreetingsExtendsThread();
        thread4.start();

        Thread thread5 = new Thread(new GreetingsImplementsThread());
        thread5.start();


        Thread thread6 = new Thread(Greetings::greetings);
        thread6.start();


        System.out.println("main...");
    }

}
