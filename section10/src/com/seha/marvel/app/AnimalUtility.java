package com.seha.marvel.app;

import com.seha.marvel.base.Animal;

public class AnimalUtility {

    public static void printName(Animal animal){
        System.out.println(animal.getName());
    }

    public static void animalEat(Animal animal){
        animal.eat();
    }


}
