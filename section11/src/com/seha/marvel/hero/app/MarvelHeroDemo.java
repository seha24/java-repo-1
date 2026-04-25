package com.seha.marvel.hero.app;

import com.seha.marvel.hero.SuperHero;
import com.seha.marvel.hero.impl.CaptainAmerica;
import com.seha.marvel.hero.impl.Developer;
import com.seha.marvel.hero.impl.IronMan;
import com.seha.marvel.hero.impl.SpiderMan;

public class MarvelHeroDemo {

    public static void main(String[] args) {
        System.out.println();

        System.out.println(SuperHero.UNIVERSE_NAME);

        System.out.println("------------------------------");

        SuperHero ironMan = new IronMan();
        invokeSuperHero(ironMan,'n');

        System.out.println("------------------------------");
        SuperHero spiderMan = new SpiderMan();
        invokeSuperHero(spiderMan,'y');

        System.out.println("------------------------------");
        SuperHero captainAmerica = new CaptainAmerica();
        invokeSuperHero(captainAmerica,'n');


        System.out.println("---------------------------------------------");
        Developer developer = new Developer();
        developer.walk();


    }

    private static void invokeSuperHero(SuperHero superHero, char charVar){
        System.out.println(superHero.userPower());
        System.out.println(superHero.stopVillain(charVar));

        //System.out.println(SuperHero.commonCharacteristics());
    }


}
