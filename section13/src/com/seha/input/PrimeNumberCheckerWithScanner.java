package com.seha.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class PrimeNumberCheckerWithScanner {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("please enter a value to check if it is a prime number:\t");
        int input1 = scanner.nextInt();

        if (isPrime(input1)) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }

        scanner.close();
    }


    private static boolean isPrime(int number){
        // A prime number is a natural number greater than 1 that has no positive divisors other than 1 and itself

        if (number <= 1 ) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0){
                return false;
            }
        }

        return true;
    }

}
