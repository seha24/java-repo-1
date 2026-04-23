package com.seha.marvel.app;


import com.seha.marvel.Villains.Akaza;
import com.seha.marvel.Villains.Muzan;

public class VillainsMain {

    public static void main(String[] args) {
        com.seha.marvel.Villains.Akaza.usePower();

        System.out.println("-------------------");
        Muzan.usePower();

        Akaza akaza = new Akaza();
        akaza.sleep();

        akaza.weakness3 = "";


        System.out.println("-------------------");
        Muzan muzan = new Muzan();
        muzan.fight();





    }

}
