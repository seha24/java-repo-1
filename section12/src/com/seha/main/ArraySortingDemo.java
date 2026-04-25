package com.seha.main;

import java.util.Arrays;
import java.util.Random;

public class ArraySortingDemo {


    public static void main(String[] args) {
        System.out.println();

         int[] array1 = {12,4,638,7,92,11,236,54};
        Arrays.sort(array1);
        System.out.println(Arrays.toString(array1));

        System.out.println("------------------------------------------------");

        int[] array2 = new int[10000];
        Random random = new Random();

        for (int i = 0; i < array2.length; i++) {
            array2[i] = random.nextInt(3000);
        }
        System.out.println(Arrays.toString(array2));

        Arrays.parallelSort(array2);
        System.out.println("sorted: ------------------");
        Arrays.parallelSort(array2);
        System.out.println(Arrays.toString(array2));

    }

}
