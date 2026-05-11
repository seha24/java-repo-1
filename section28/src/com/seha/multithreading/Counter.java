package com.seha.multithreading;

public class Counter {

    private int count = 0;


    public void incrementButUnsynchronised() {
        count++;
    }


    /*
    public synchronized void incrementAndSynchronised() {
        count++;
    }
    */

    public void incrementAndSynchronised() {

        synchronized (Counter.class){
            count++;
        }
    }


    public int getCount() {
        return count;
    }

}
