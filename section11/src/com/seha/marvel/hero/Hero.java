package com.seha.marvel.hero;

public interface Hero {

    //void walk();                                  // 1- abstract method

    //default void walk(){                          // 2- default method
    //    System.out.println("hero walking...");
    //}

    default void walk(){                            // 3- default method
        System.out.println("hero walking...");
    }




}
