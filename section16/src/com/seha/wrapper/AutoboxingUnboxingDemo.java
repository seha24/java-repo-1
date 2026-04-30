package com.seha.wrapper;

public class AutoboxingUnboxingDemo {

    public static void main(String[] args) {

        // autoboxing
        Integer integer1 = 20;
        Character character1 = 'A';
        Boolean aBoolean1 = true;

        // autoUnboxing
        int var1 = integer1;
        char var2 = character1;
        boolean var3 = aBoolean1;

        System.out.println(var1);
        System.out.println(var2);
        System.out.println(var3);

        System.out.println("------");
        Integer integer2 = null;
        //int var4 = integer2;
        //System.out.println(var4);

        Integer integer3 = null;
        integer3 = Integer.valueOf(10);
        int var5 = integer3;
        System.out.println(var5);



    }

}
