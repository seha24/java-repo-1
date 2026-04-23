package com.seha.marvel.base;

public class Villain {

    protected String name;
    protected int age;

    public String power;

    protected static String backStory;



    private void eat(String food){
        System.out.println("villain is eating" + food);
    }

    protected void walk(){
        System.out.println("villain is walking...");
    }

    public void sleep(){
        System.out.println("villain is sleeping...");
    }

    void scheme(){
        System.out.println("villain is scheming...");
    }



}
