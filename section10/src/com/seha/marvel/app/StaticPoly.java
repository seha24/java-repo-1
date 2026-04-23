package com.seha.marvel.app;

import com.seha.marvel.heros.IronMan;

public class StaticPoly {

    public static void main(String[] args) {

        IronMan ironMan1 = new IronMan();

        // Static Polymorphism
        ironMan1.eat("cheese Berger");
        System.out.println("--------");
        ironMan1.eat("cheese Berger",3);
        System.out.println("--------");
        ironMan1.eat();
        System.out.println("--------");
        ironMan1.eat(3,"cheese Berger");


    }

}
