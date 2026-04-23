package com.seha.marvel.animals;

import com.seha.marvel.base.Animal;

// Dog "is a …" is an animal
public class Dog extends Animal {


    public void eat(){
        System.out.println("dog is eating...");
    }

    public void bark(){
        System.out.println("dog is barking...");
    }



}
