package com.seha.marvel.app;

import com.seha.marvel.base.Vehicle;
import com.seha.marvel.vehicle.Car;

public class TestMethodHiding {

    public static void main(String[] args) {

        Vehicle vehicle = new Car();    //upcasting
        Car car = new Car();

        Vehicle.start();
        Car.start();

        System.out.println("-------------");
        vehicle.start();
        car.start();

        System.out.println("-------------");
        ((Vehicle) car).start();

        System.out.println("-------------");
        vehicle = car;
        vehicle.start();
        ((Car) vehicle).start();

        System.out.println("------------------------------------");



    }


}
