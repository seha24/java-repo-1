package com.seha.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PrimeNumberChecker {

    public static void main(String[] args) throws IOException {

        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        System.out.print("please enter a value to check if it is a prime number:\t");
        String input1 = bufferedReader.readLine();

        if (isPrime(Integer.parseInt(input1))) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }


        bufferedReader.close();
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
