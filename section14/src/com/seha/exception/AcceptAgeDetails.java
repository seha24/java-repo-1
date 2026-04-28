package com.seha.exception;

import com.seha.exception.custom.InvalidAgeException;

import java.util.Scanner;

public class AcceptAgeDetails {

    public static void main(String[] args) throws InvalidAgeException{

        Scanner scanner = new Scanner(System.in);
        System.out.print("please enter your age:\t");
        int age = scanner.nextInt();

        if ((age <= 0) ||  (age > 105)){
            //throw new Exception("invalid age entered, please try again.");
            throw new InvalidAgeException("invalid age entered, please try again (age between 1 and 105)");
        }

        System.out.print("age is:\t" + age);




    }


}
