package com.seha.multithreading;

public class SharedBooleanResource {

    private volatile boolean flag = false;

    public void setFlag(){
        flag = true;
        System.out.println("flag is set!");
    }

    public void doWork(){
        while (!flag) {
            System.out.println("working...");
        }

        System.out.println("work stopped!");
    }

}
