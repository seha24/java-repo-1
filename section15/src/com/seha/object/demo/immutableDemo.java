package com.seha.object.demo;

public class immutableDemo {

    public static void main(String[] args) {

        ImmutablePerson immutablePerson = new ImmutablePerson("Jack", "doctor");

        System.out.println(immutablePerson.getOccupation());

        //immutablePerson.setOccupation("software engineer");
        //System.out.println(immutablePerson.getOccupation());

    }

}
