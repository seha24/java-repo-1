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




    }

}
