package com.seha.marvel.hero.impl;

import com.seha.marvel.hero.SuperHero;

public class CaptainAmerica implements SuperHero {

    @Override
    public String userPower() {
        System.out.println("CaptainAmerica using his power...");
        return "CaptainAmerica using his power...";
    }

    @Override
    public String stopVillain(char charVar) {
        if (charVar == 'y') {
            System.out.println("CaptainAmerica smashed the villain!");
            return "CaptainAmerica smashed the villain!";
        } else {
            System.out.println("CaptainAmerica arrested the villain!");
            return "CaptainAmerica arrested the villain!";
        }
    }

}
