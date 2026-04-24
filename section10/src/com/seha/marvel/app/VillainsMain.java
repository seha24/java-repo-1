package com.seha.marvel.app;


import com.seha.marvel.Villains.Akaza;
import com.seha.marvel.Villains.Kira;
import com.seha.marvel.Villains.Muzan;
import com.seha.marvel.base.Villain;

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


        System.out.println("------------------ KIRA 1 ----------------------");
        Kira kira1 = new Kira("Kira laugh mode", "L", "plan: *********");
        System.out.println(kira1.mood);
        System.out.println(kira1.target);
        System.out.println(kira1.plan);
        System.out.println(kira1.name);
        System.out.println(kira1.power);
        System.out.println(kira1.backStory);
        System.out.println(kira1.age);
        // Casting 'kira1' to 'Villain' is redundant
        System.out.println(((Villain)kira1).name);
        System.out.println(((Villain)kira1).power);
        System.out.println(((Villain)kira1).backStory);
        System.out.println(((Villain)kira1).age);


        System.out.println("------------------ KIRA 2 ----------------------");
        Kira kira2 = new Kira("Yagami Raito","death note","student",16);
        System.out.println(kira2.mood);
        System.out.println(kira2.target);
        System.out.println(kira2.plan);
        System.out.println(kira2.name);
        System.out.println(kira2.power);
        System.out.println(kira2.backStory);
        System.out.println(kira2.age);
        // Casting 'kira2' to 'Villain' is redundant
        System.out.println("--------------");
        System.out.println(((Villain)kira2).name);
        System.out.println(((Villain)kira2).power);
        System.out.println(((Villain)kira2).backStory);
        System.out.println(((Villain)kira2).age);

        System.out.println("------------------ KIRA 1 methods----------------------");
        System.out.println(kira1.getPower());
        kira1.writeNames();
        System.out.println(kira1.getPower());
        System.out.println("--------------");
        kira1.scheme();

        System.out.println();
        System.out.println("------------------ KIRA 2 methods----------------------");
        System.out.println(kira2.getPower());
        kira2.writeNames();
        System.out.println(kira2.getPower());
        System.out.println("--------------");
        kira2.scheme();

    }

}
