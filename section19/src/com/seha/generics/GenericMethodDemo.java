package com.seha.generics;

import java.util.Arrays;

public class GenericMethodDemo {

    public static void main(String[] args) {

        Integer[] array1 = {1,2,3,4,5,6,7,8,9,10};
        String[] array2 = {"hello","there","how","are","you"};

        printArray(array1);
        System.out.println();
        printArray(array2);

    }


    private static <T> void printArray(T[] array){
        //System.out.println(Arrays.toString(array));

        for (T element : array) {
            System.out.print(element + "|");
        }


    }


}
