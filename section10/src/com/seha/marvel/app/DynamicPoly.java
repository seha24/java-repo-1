package com.seha.marvel.app;

import com.seha.marvel.base.Person;
import com.seha.marvel.heros.IronMan;

public class DynamicPoly {

    public static void main(String[] args) {
        //Person person1 = new Person();
        Person person1 = new IronMan();  //upcasting
        person1.walk();  //IronMan walk method is invoked

        System.out.println("------------------------------------");
        Person person2 = new IronMan();  //upcasting
        person2.eat("cheese Berger");


        System.out.println("------------------------------------");
        IronMan ironMan1 = (IronMan) person2;
        ironMan1.publicCallOverriddenEatMethod();


    }


}
