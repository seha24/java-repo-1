package com.seha.multithreading;

public class SumThread extends Thread{

    private long startIndex;
    private long endIndex;
    private long result;


    public SumThread(long startIndex, long endIndex){
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    public long getResult() {
        return result;
    }


    @Override
    public void run(){

        for (long i = startIndex; i <= endIndex; i++) {
            result += i;
        }
    }

}
