package com.seha.marvel.hero;


public interface SuperHero extends Person, Hero{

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
        System.out.println("i'm method1, my role is to prevent redundancy");
        System.out.println("i'm a private method, i won't be inherited by the implementations classes");
        System.out.println();
        System.out.println("common logic shared by multiple default method is here!");
        return "";
    }

    static String commonCharacteristics(){
        return "power over 9000!, never back down";
    }

    //1 ---------------------------- [abstract - abstract]
    //@Override
    //void walk();


    //2 ---------------------------- [default - abstract]

        //--------------------- first approach
            //@Override
            //void walk();

        //--------------------- second approach
    //      default void walk(){
    //          //Hero.super.walk();    //we can invoke the super default method
    //          System.out.println("superhero walking..."); //own business logic
    //      }


    //3 ---------------------------- [default - default]
        //--------------------- first approach
            //@Override
            //void walk();

        //--------------------- second approach
            default void walk(){
                Hero.super.walk();      //we can invoke the super default method
                Person.super.walk();    //we can invoke the super default method
                //System.out.println("superhero walking...");   //------ third approach, our own business logic
            }



}
