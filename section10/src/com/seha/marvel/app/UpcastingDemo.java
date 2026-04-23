package com.seha.marvel.app;

import com.seha.marvel.animals.Cat;
import com.seha.marvel.animals.Dog;
import com.seha.marvel.base.Animal;

public class UpcastingDemo {

    public static void main(String[] args) {
        Animal animal1 = new Animal();
        animal1.setName("Takamura");
        System.out.println(animal1.getName());
        animal1.eat();
        System.out.println("-----");
        AnimalUtility.printName(animal1);
        AnimalUtility.animalEat(animal1);

        System.out.println("------------------------");

        animal1 = new Dog();
        System.out.println(animal1.getName());
        animal1.setName("Pakkun");
        System.out.println(animal1.getName());
        animal1.eat();
        System.out.println("-----");
        AnimalUtility.printName(animal1);
        AnimalUtility.animalEat(animal1);

        System.out.println("------------------------");

        //Animal animal2 = new Cat();
        Cat animal2 = new Cat();
        animal2.setName("Korin");
        animal2.eat();
        System.out.println("-----");
        AnimalUtility.printName(animal2);
        AnimalUtility.animalEat(animal2);



    }



}
