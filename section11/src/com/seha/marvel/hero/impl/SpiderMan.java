package com.seha.marvel.hero.impl;

import com.seha.marvel.hero.SuperHero;

public class SpiderMan implements SuperHero {


    @Override
    public String userPower() {
        System.out.println("SpiderMan using his power...");
        return "SpiderMan using his power...";
    }

    @Override
    public String stopVillain(char charVar) {
        if (charVar == 'y') {
            System.out.println("SpiderMan smashed the villain!");
            return "SpiderMan smashed the villain!";
        } else {
            System.out.println("SpiderMan arrested the villain!");
            return "SpiderMan arrested the villain!";
        }
    }

    @Override
    public String trackVillainsLocation(){
        System.out.println("--- SpiderMan - trackVillainsLocation override method running ---");

        String location = "new york";
        System.out.println("green goblin location detected: " + location);
        return location;
    };

    /*public*/ static String commonCharacteristics(){
        return "power over 9000!, never back down";
    }

}
