package com.seha.marvel.hero;


public interface SuperHero extends Person{

    /*public static final*/ String UNIVERSE_NAME = "marvel";

    /*public*/ String userPower();

    /**
     * if y : received smash the villain
     * if n : arrest the villain
     * @param charVar indicated y or n
     * @return - returns the status
     */
    String stopVillain(char charVar);


    //String trackVillainsLocation();   // abstract method
                                        // => compilation error
                                        // => subclasses must implement it

    default String trackVillainsLocation(){
        System.out.println("--- SuperHero interface - trackVillainsLocation default method running ---");

        String location = "Geonosis";
        System.out.println("villains location is " + location);
        return location;
    };

    private String method1(){
        return "";
    }


}
