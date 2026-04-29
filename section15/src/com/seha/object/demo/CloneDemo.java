package com.seha.object.demo;

public class CloneDemo {

    public static void main(String[] args) throws CloneNotSupportedException {

        Person person1 = new Person("john",30,'M',1234567);
        Person person2 = person1;

        person2.setName("John Marston");
        person1.setName("Micah Bell");

        System.out.println(person2.getName());

        System.out.println("---------------------------------------------------");

        Person person3 = new Person("Lenny",20,'M',1234567);
        Person person4 = (Person) person3.clone();

        System.out.println(person3);
        System.out.println(person4);

        System.out.println("----------");
        person3.setName("Arthur Morgan");
        person3.setAge(38);
        person4.setName("Sadie Adler");
        person4.setGender('F');
        person4.setAge(28);

        System.out.println(person3);
        System.out.println(person4);

    }

}