package com.seha.main;

import java.util.Arrays;

public class JaggedArrayDemo {

    public static void main(String[] args) {

        int[][] array = new int[4][];   // jagged array

        int[] array1 = {123,45,67,89};
        int[] array2 = {};
        int[] array3 = {12,60};
        int[] array4 = {12,34,56,78,91,23,45,6};

        array[0] = array1;
        array[1] = array2;
        array[2] = array3;
        array[3] = array4;

        System.out.println(Arrays.deepToString(array));

    }

}
