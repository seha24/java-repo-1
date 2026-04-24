package com.seha.marvel.vehicle;

import com.seha.marvel.base.Vehicle;

public class Car extends Vehicle {

    public int horsePower;
    public String color;
    public String turningRadius;
    public boolean isAutomatic;
    public static final String TIRES = "4 tires";

    //Constructor
    public Car(){
        super("desert");

        System.out.println("Car class default constructor running...");
        this.horsePower = 150;
        this.color = "black";
        this.turningRadius = "7.23";
        //this.madeFor = "road";
        this.isAutomatic = true;
    }

    public static void start(){
        System.out.println("Car starting...");
    }

    public void printCarDetails(){
        System.out.println("color field in the Car class: " + color);
        System.out.println("color field in the Super class Vehicle: " + super.color);
    }

}
