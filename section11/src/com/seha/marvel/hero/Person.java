package com.seha.marvel.hero;

public interface Person {

    public static void main(String[] args) {
        System.out.println("person interface - static main method running....");
    }

    //void walk();    // 1- abstract method

    //void walk();    // 2- abstract method

    default void walk(){                            // 3- default method
        System.out.println("person walking...");
    }



}
