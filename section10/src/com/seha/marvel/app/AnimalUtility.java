package com.seha.marvel.app;

import com.seha.marvel.animals.Cat;
import com.seha.marvel.animals.Dog;
import com.seha.marvel.base.Animal;

public class AnimalUtility {

    public static void printName(Animal animal){
        System.out.println(animal.getName());
    }

    public static void animalEat(Animal animal){
        animal.eat();
    }

    public static void performAction(Animal animal){

        if(animal instanceof Dog){
            //((Dog) animal).bark();
            Dog dog = (Dog) animal;
            dog.bark();
        } else if (animal instanceof Cat cat) {
            //Cat cat = (Cat) animal;
            cat.meow();
        }else{
            System.out.println("Casting failed: The actual object is not a Cat nor a Dog instance.");
        }
    }



}
