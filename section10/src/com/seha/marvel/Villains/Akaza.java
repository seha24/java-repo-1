package com.seha.marvel.Villains;

public class Akaza extends Muzan{



    public static void main(String[] args) {
        Akaza.weakness2 = "Sun";

        Akaza akaza  = new Akaza();
        akaza.weakness1 = "fire breath";

        Muzan muzan  = new Muzan();
        muzan.fight();
        akazaMethod1();
    }

    static void akazaMethod1(){
        //backStory = "akaza backstory begin";
        System.out.println("-------akazaMethod1--------");
        System.out.println("ruin muzan plan");

        Akaza.subordinates = 2;
        System.out.println("subordinates: " + subordinates);
        subordinates = 3;
        System.out.println("Akaza.subordinates: " + Muzan.subordinates);
        System.out.println("subordinates: " + subordinates);



    }


}


