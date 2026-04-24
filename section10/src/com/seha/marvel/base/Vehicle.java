package com.seha.marvel.base;

public class Vehicle {

    // Vehicle -"has a …"- has an Engine
    // aggregation
    // composition
    Engine engine;

    public int horsePower;
    public String color;
    public double turningRadius;
    public static final int TIRES = 4;
    public String madeFor;

    //Constructor
    public Vehicle(String madeFor){
        System.out.println("Vehicle class default constructor running...");
        this.horsePower = 120;
        this.color = "white";
        this.turningRadius = 5.23;
        this.madeFor = madeFor;
    }

    public static void start(){
        System.out.println("vehicle starting...");
    }

}
