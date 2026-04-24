package com.seha.marvel.base;

public class Villain {

    public String name;
    public int age;
    public String power;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPower() {
        return power;
    }

    public void setPower(String power) {
        this.power = power;
    }

    public String getBackStory() {
        return backStory;
    }

    public void setBackStory(String backStory) {
        this.backStory = backStory;
    }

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

    public void scheme(){
        System.out.println("villain is scheming...");
    }



}
