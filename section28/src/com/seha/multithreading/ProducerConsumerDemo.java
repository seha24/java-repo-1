package com.seha.multithreading;

public class ProducerConsumerDemo {

    public static void main(String[] args) {

        SharedResource sharedResource = new SharedResource();

        Thread producerThread1 = new Thread(
                () -> {
                    for (int i = 1; i < 6; i++) {
                        sharedResource.produce(i);
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                }
        );


        Thread consumerThread1 = new Thread(
                () -> {
                    for (int i = 1; i < 6; i++) {
                        sharedResource.consume();
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                }
        );

        producerThread1.start();
        consumerThread1.start();

    }

}
