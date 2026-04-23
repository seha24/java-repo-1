package com.seha.marvel.base;

public class Person {

    protected String name;
    protected int age;
    public static int numberOfHands = 2;

    public void eat(String food){
        System.out.println("person is eating " + food);
    }
    public void walk(){
        System.out.println("person is walking...");
    }
    public void sleep(){
        System.out.println("person is sleeping...");
    }

    private void calcAge(int year){
        System.out.println("calcAge instance method run...");
    }

}
