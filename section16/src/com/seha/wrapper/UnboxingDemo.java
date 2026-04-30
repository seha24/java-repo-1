package com.seha.wrapper;

public class UnboxingDemo {

    public static void main(String[] args) {

        int num1 = 20;
        Integer integer1 = Integer.valueOf(num1);
        Double aDouble1 = Double.valueOf("2.0");
        Character character1 = Character.valueOf('A');

        System.out.println(integer1);
        System.out.println(aDouble1);
        System.out.println(character1);

        System.out.println("------------------------------");
        int var1 = integer1.intValue();
        double var2 = aDouble1.doubleValue();
        char var3 = character1.charValue();

        System.out.println(var1);
        System.out.println(var2);
        System.out.println(var3);


    }

}
