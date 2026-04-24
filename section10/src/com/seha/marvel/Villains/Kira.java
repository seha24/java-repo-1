package com.seha.marvel.Villains;

import com.seha.marvel.base.Villain;

public class Kira extends Villain {


    public String mood;
    public String target;
    public String plan;

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public Kira(String mood, String target){
        this.mood = mood;
        this.target = target;

    }

    public Kira (String mood, String target, String plan){
        this(mood,target);
        this.plan = plan;
    }

    public Kira (String name, String power, String backStory, int age){
        super(name,power,backStory,age);
    }

    public void writeNames(){
        super.power = "use Ryuk's notebook";
        //power = "No Talk no Jutsu";
        System.out.println("done!");
    }


    public void scheme(){
        super.scheme();
        //scheme(); //compilation error : java.lang.StackOverflowError

        System.out.println("Kira knows exactly what to do");
    }


}
