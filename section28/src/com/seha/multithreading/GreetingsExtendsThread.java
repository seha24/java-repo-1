package com.seha.multithreading;

public class GreetingsExtendsThread extends Thread{


    @Override
    public void run() {
        System.out.println("(GreetingsThread) - greetings...");
    }

}
