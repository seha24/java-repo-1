package com.seha.main;

public class ArrayForLoopDemo {

    public static void main(String[] args) {

        int[] mobileNumbers1 = new int[100];

        mobileNumbers1[10] = 22000111;
        mobileNumbers1[20] = 22000222;
        mobileNumbers1[33] = 22000333;
        mobileNumbers1[40] = 22000444;
        mobileNumbers1[50] = 22000555;
        mobileNumbers1[60] = 22000666;
        mobileNumbers1[70] = 22000777;

        for (int i = 0; i < mobileNumbers1.length; i++) {
            System.out.println("index" + "[" + i + "]" + " = " + mobileNumbers1[i]);
        }

        System.out.println("------------------------------------------------");
        String[] names = new String[]{"Hurley","Charlie","Jin","Desmond","Sayid"};

        for (int i = 0; i < names.length; i++) {
            System.out.println("his name is: " + "[" + i + "]" + " = " + names[i]);
        }

    }

}
