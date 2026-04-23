package com.seha.marvel.vehicle;

import com.seha.marvel.base.Vehicle;

public class Car extends Vehicle {

    public int horsePower = 150;
    public String color = "Black";
    public double turningRadius = 5.23;
    public boolean isAutomatic = true;
    public static final String TIRES = "4 tires";


    public static void start(){
        System.out.println("Car starting...");
    }

    public void printCarDetails(){
        System.out.println("color field in the Car class: " + color);
        System.out.println("color field in the Super class Vehicle: " + super.color);
    }


}
