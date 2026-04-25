package com.seha.main;

import java.util.Arrays;

public class ArrayCopyDemo {

    public static void main(String[] args) {
        System.out.println();

        int[] oldArray1 = {1,2,3,4,5};
        int[] newArray1 = new int[10];

        copyArrayUsingLoop(oldArray1,newArray1);

        for (int num : newArray1){
            System.out.print(num + "|");
        }


        System.out.println();
        System.out.println("---------------------------------");
        int[] oldArray2 = {1,2,3,4,5};
        int[] newArray2 = new int[oldArray2.length + 5];

        System.arraycopy(oldArray2,0, newArray2,5, oldArray2.length);

        for (int num : newArray2){
            System.out.print(num + "|");
        }


        System.out.println();
        System.out.println("---------------------------------");
        int[] oldArray3 = {1,2,3,4,5};
        //int[] newArray3 = Arrays.copyOf(oldArray3, 10);
        //int[] newArray3 = Arrays.copyOf(oldArray3, 2);
        int[] newArray3 = Arrays.copyOfRange(oldArray3, 2,5);

        for (int num : newArray3){
            System.out.print(num + "|");
        }

    }


    private static void copyArrayUsingLoop(int[] oldArray, int[] newArray){

        for (int i = 0; i < oldArray.length; i++) {
            newArray[i] = oldArray[i];
        }
    }

}
