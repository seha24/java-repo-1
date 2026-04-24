package com.seha.marvel.base;

public class Villain {

    public String name;
    public int age;
    public String power;
    public String backStory;


    public Villain(){

    }

    public Villain(String name, String power, String backStory, int age) {
        this.name = name;
        this.power = power;
        this.backStory = backStory;
        this.age = age;
    }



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
