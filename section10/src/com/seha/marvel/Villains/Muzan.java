package com.seha.marvel.Villains;

import com.seha.marvel.base.Villain;

public class Muzan extends Villain {

    static int subordinates;
    int subordinates2 = 0;
    protected String weakness1;
    protected static String weakness2;
    public String weakness3;

    public static void main(String[] args) {
        usePower();
    }

    public static void usePower(){
        System.out.println("Demon is now using his power!");
    }

    public void fight(){
        Akaza.akazaMethod1();
        System.out.println("----------muzan fight--------");
        System.out.println("muzan start fighting...");


        Akaza.subordinates = 0;
        System.out.println("subordinates: " + subordinates);
        subordinates = 100;
        Muzan.subordinates = 99;
        System.out.println("Akaza.subordinates: " + Akaza.subordinates);
        System.out.println("Muzan.subordinates: " + Muzan.subordinates);
        System.out.println("subordinates: " + subordinates);

        Muzan muzan = new Muzan();
        System.out.println("muzan.subordinates2:" + muzan.subordinates2);


        System.out.println(":/");
    }

}
