package com.seha.multithreading;

public class NonThreadDemo {

    public static void main(String[] args) {

        for (int i = 0; i < 100; i++) {
            System.out.printf("value:%d\t", i);
        }

        System.out.println();
        for (int i = 100; i < 200; i++) {
            System.out.printf("value:%d\t", i);
        }


    }

}
