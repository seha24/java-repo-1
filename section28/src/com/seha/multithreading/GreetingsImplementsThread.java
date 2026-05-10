package com.seha.multithreading;

public class GreetingsImplementsThread implements Runnable{


    @Override
    public void run() {
        System.out.println("(GreetingsImplementsThread) - greetings...");
    }

}
