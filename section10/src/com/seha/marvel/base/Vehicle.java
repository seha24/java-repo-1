package com.seha.marvel.base;

public class Vehicle {

    // Vehicle -"has a …"- has an Engine
    // aggregation
    // composition
    Engine engine;

    public int horsePower = 120;
    public String color = "While";
    public double turningRadius = 5.23;
    public static final int TIRES = 4;





    public static void start(){
        System.out.println("vehicle starting...");
    }

}
