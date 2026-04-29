package com.seha.object.demo;

import java.util.Objects;

public class HashCodeEqualsDemo {

    public static void main(String[] args) {

        Person person1 = new Person("Thomas",28,'M',13091971);
        Person person2 = new Person("Thomas",28,'M',13091971);
        Person person3 = new Person("John",28,'M',13091971);

        //System.out.println(Objects.hash(person1));
        //System.out.println(Objects.hash(person2));

        System.out.println("-------------------------------");
        System.out.println(person1.hashCode());
        System.out.println(person2.hashCode());
        System.out.println(person3.hashCode());

        System.out.println("-------------------------------");
        System.out.println(person1.equals(person2));
        System.out.println(person1.equals(person3));

        System.out.println("-------------------------------");
        System.out.println(person1);
        System.out.println(person2);


    }

}
