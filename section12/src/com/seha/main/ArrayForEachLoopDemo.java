package com.seha.main;

public class ArrayForEachLoopDemo {

    public static void main(String[] args) {
        System.out.println();

        //int[] numbers = new int[5];
        int[] numbers = {1,2,3,4,5};

        for (int number : numbers){
            System.out.println(number);
        }

        System.out.println("------------------------------------------------");
        String[] names = new String[]{"Hurley","Charlie","Jin","Desmond","Sayid"};

        for (String name : names){
            System.out.println(name);
        }

        System.out.println("------------------------------------------------");
        for (int i = 0; i < names.length; i++) {
            names[i] = names[i].toUpperCase();
        }

        for (String name : names){
            System.out.println(name);
        }


    }


}
