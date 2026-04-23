package com.seha.marvel.app;

import com.seha.marvel.base.Vehicle;
import com.seha.marvel.vehicle.Car;

public class TestFieldHiding {

    public static void main(String[] args) {

        Car car1 = new Car();
        System.out.println(car1.color);
        System.out.println(car1.isAutomatic);
        System.out.println(car1.turningRadius);
        System.out.println(car1.horsePower);
        System.out.println(Car.TIRES);
        System.out.println(car1.TIRES);

        System.out.println("---------------------");
        Vehicle vehicle1 = car1; //upcasting
        System.out.println(vehicle1.color);
        //System.out.println(vehicle1.isAutomatic);
        System.out.println(vehicle1.turningRadius);
        System.out.println(vehicle1.horsePower);
        System.out.println(Vehicle.TIRES);
        System.out.println(vehicle1.TIRES);

        System.out.println("---------------------");
        car1.printCarDetails();


    }


}
