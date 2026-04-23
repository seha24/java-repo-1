package com.seha.marvel.app;

import com.seha.marvel.base.Person;
import com.seha.marvel.heros.IronMan;

public class DynamicPoly {

    public static void main(String[] args) {
        //Person person = new Person();
        Person person = new IronMan();  //upcasting
        person.walk();  //IronMan walk method is invoked


    }


}
