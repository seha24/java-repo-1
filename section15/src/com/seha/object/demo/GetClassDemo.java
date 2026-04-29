package com.seha.object.demo;

public class GetClassDemo {

    public static void main(String[] args) {

        Person person1 = new Person();
        System.out.println(person1.getClass());
        System.out.println("--------------------------");

        Class personClass = person1.getClass();
        System.out.println(personClass.getName());
        System.out.println(personClass.getSimpleName());
        System.out.println(personClass.getPackageName());



    }

}
