package com.seha.exception;

import com.seha.exception.custom.DivideByZeroUncheckedException;

import java.util.Scanner;

public class DivideByZero {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("please enter numerator:\t");
        int numerator =  scanner.nextInt();

        try {
            System.out.print("please enter denominator:\t");
            int denominator =  scanner.nextInt();

            if (denominator == 0){ throw new DivideByZeroUncheckedException("denominator == 0 not allowed!");
            }

            int result = numerator / denominator;
            System.out.println(result);

        } catch (DivideByZeroUncheckedException e) {
            System.out.println(e.getMessage());
        }
    }
}
