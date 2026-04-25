package com.seha.main;

public class ArrayLengthDemo {

    public static void main(String[] args) {
        System.out.println();

        int[] numbers1 = new int[5];
        //int[] numbers2 = new int[5];
        //int[] numbers3 = {1,2,3,4,5};
        //int[] numbers4 = new int[]{1,2,3,4,5};

        String[] names = new String[]{"Hurley","Charlie","Jin"};
        int[] mobilesNumbers = new int[50];

        System.out.println("array, numbers1:        " + numbers1.length);
        System.out.println("array, names:           " + names.length);
        System.out.println("array, mobilesNumbers:  " + mobilesNumbers.length);

        System.out.println("------------------------------------------------");
        //Double[] prices1 = new Double[Integer.MAX_VALUE + 1];  //Exception in thread "main" java.lang.NegativeArraySizeException
        //Double[] prices1 = new Double[Integer.MAX_VALUE];      //Exception in thread "main" java.lang.OutOfMemoryError
        Double[] prices1 = new Double[1000];
        System.out.println("array, prices1:          " + prices1.length);

        //Double[] prices2 = new Double[-1000];
        //System.out.println("array, prices2:          " + prices2.length);

        System.out.println("------------------------------------------------");
        char[] grades1 = new char[0];
        char[] grades2 = {};
        System.out.println("array, grades1:          " + grades1.length);
        System.out.println("array, grades2:          " + grades2.length);

    }

}
