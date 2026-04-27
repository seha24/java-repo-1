package com.seha.exception;

import java.util.Scanner;

public class ThrowDemo {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Division division = new Division();

        System.out.print("please enter the numerator value:\t");
        String numeratorValue =  scanner.next();

        System.out.print("\nplease enter the denominator value:\t");
        String denominatorValue =  scanner.next();

        if (denominatorValue.equals("0")){
            throw new ArithmeticException("division by zero!");
        }

        double var1 = division.divide(numeratorValue, denominatorValue);
        System.out.println(var1);

    }


}
