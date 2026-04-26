package com.seha.main;

import java.util.Arrays;

public class FillDemo {

    public static void main(String[] args) {

        int[] numbers1 = new int[10];
        System.out.println(Arrays.toString(numbers1));

        Arrays.fill(numbers1, 99);
        System.out.println(Arrays.toString(numbers1));

        System.out.println("----------------------------------------");

        int[] numbers2 = new int[10];
        System.out.println(Arrays.toString(numbers2));

        //Arrays.setAll(numbers2, i -> i);
        Arrays.setAll(numbers2, i -> 88);
        System.out.println(Arrays.toString(numbers2));



    }


}
