package com.seha.main;

import java.util.Arrays;

public class SearchDemo {

    public static void main(String[] args) {

        int[] numbers  = {12,34,5,67,89,12,34,5,67,89};
        Arrays.sort(numbers);
        for (int num : numbers) {System.out.print(num + "|");}

        System.out.println();
        int searchedValue = 12;
        int index = Arrays.binarySearch(numbers, searchedValue);

        if (index >= 0) {
            System.out.println("value " + searchedValue + " found in index: " + index);
        } else {
            System.out.println("value " + searchedValue + " not found! " + index);  // index equals to -(insertion point) - 1
        }

    }

}