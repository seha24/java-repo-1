package com.seha.marvel.Villains;

import com.seha.marvel.base.Villain;

public class Kira extends Villain {


    public String mood;
    public String target;
    public String plan;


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

}
