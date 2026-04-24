package com.seha.marvel.hero.impl;

import com.seha.marvel.hero.SuperHero;

public class IronMan implements SuperHero {


    @Override
    public String userPower() {
        System.out.println("---IronMan class--- "+ UNIVERSE_NAME);
        System.out.println("IronMan using his power...");
        return "IronMan using his power...";
    }

    @Override
    public String stopVillain(char charVar) {

        if (charVar == 'y') {
            System.out.println("IronMan smashed the villain!");
            return "IronMan smashed the villain!";
        } else {
            System.out.println("IronMan arrested the villain!");
            return "IronMan arrested the villain!";
        }
    }

}
