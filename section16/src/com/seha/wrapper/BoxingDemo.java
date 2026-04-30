package com.seha.wrapper;

public class BoxingDemo {

    public static void main(String[] args) {

        System.out.println("------------ first approach: not recommended ------------");
        int num1 = 20;
        Integer integer1 = new Integer(num1);
        Double aDouble1 = new Double("2.0");
        Double doubleObj1 = new Double(2.0);
        Character character1 = new Character('A');

        System.out.println(integer1);
        System.out.println(aDouble1);
        System.out.println(doubleObj1);
        System.out.println(character1);

        System.out.println("------------ second approach: recommended ------------");
        int num2 = 20;
        Integer integer2 = Integer.valueOf(num2);
        Double aDouble2 = Double.valueOf("2.0");
        Character character2 = Character.valueOf('A');

        System.out.println(integer2);
        System.out.println(aDouble2);
        System.out.println(character2);


        System.out.println("-----------------------------------------------------");
        int num3 = Integer.parseInt("10");
        System.out.println(num3);


    }

}
