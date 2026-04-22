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



    }


}
