package com.seha.marvel.app;

import com.seha.marvel.animals.Cat;
import com.seha.marvel.animals.Dog;
import com.seha.marvel.base.Animal;

public class DowncastingDemo {

    public static void main(String[] args) {
        
        Animal animal1;
        Dog dog1 = new Dog();
        animal1 = dog1; //upcasting

        //Dog dog2;
        //dog2 = (Dog) new Animal();


        //Dog dog3 = animal1;  //compilation error! by default down casting is not allowed!


        dog1 = (Dog) animal1;
        Dog dog3 = (Dog) animal1;   //down casting is now allowed


        //Cat cat1 = (Cat) animal1;


        //Animal animal2 = new Animal();
        //Cat cat2 = (Cat) animal2;

        Animal animal3 = new Cat(); //upcasting
        Cat cat3 = (Cat) animal3; // downcasting


        System.out.println("--------------------------------------");

        if (animal1 instanceof Cat) {
            Cat cat1 = (Cat) animal1;   //The object is a Cat for the first place.
        } else {
            System.out.println("Casting failed: The actual object is not a Cat instance.");
        }

        System.out.println("--------------------------------------");

        Dog dog4 = new Dog();
        Animal animal4 = dog4;  //upcasting             //*
        AnimalUtility.performAction(animal4);

        Dog dog5 = (Dog) animal4; //downcasting
        AnimalUtility.performAction(dog5);

        Animal animal5 = new Animal();
        AnimalUtility.performAction(animal5);

        Dog dog6 = new Dog();
        Cat cat4 = new Cat();
        AnimalUtility.performAction(dog6);              //*
        AnimalUtility.performAction(cat4);



    }

}
