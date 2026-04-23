package com.seha.marvel.app;

import com.seha.marvel.base.Person;
import com.seha.marvel.heros.IronMan;

public class MarvelsMain {

    public static void main(String[] args) {

        IronMan ironMan = new IronMan();
        ironMan.walk();
        ironMan.eat("american cheeseburger");
        ironMan.sleep();
        ironMan.usePower();


        System.out.println("-------------------------------");
        Person person1 = new Person();

        int hashCodePerson1 = person1.hashCode();
        System.out.println(hashCodePerson1);

        String strPerson1 = person1.toString();
        System.out.println(strPerson1);






    }


}
