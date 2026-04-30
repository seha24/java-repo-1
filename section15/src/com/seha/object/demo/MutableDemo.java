package com.seha.object.demo;

public class MutableDemo {

    public static void main(String[] args) {

        MutablePerson mutablePerson = new MutablePerson("Jack", "doctor");
        System.out.println(mutablePerson.getOccupation());

        mutablePerson.setOccupation("software engineer");
        System.out.println(mutablePerson.getOccupation());

    }

}
