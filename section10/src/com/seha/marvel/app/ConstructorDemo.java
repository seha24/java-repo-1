package com.seha.marvel.app;

import com.seha.marvel.base.Vehicle;
import com.seha.marvel.vehicle.Car;

public class ConstructorDemo {

    public static void main(String[] args) {

        System.out.println();
        Car car1 = new Car();

        System.out.println("----------------");
        System.out.println(car1.turningRadius);
        System.out.println(((Vehicle)car1).turningRadius);
        System.out.println(car1.madeFor);

    }


}
