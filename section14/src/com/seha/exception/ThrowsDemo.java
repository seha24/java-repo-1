package com.seha.exception;

public class ThrowsDemo {

    public static void main(String[] args) {

        Division division = new Division();

        //double var1 = division.divide("4","2");
        //double var1 = division.divide("4","0");
        //double var1 = division.divide("quattro","2");

        try {
            double var1 = division.divide("4","2");
            //double var1 = division.divide("4","0");
            //double var1 = division.divide("quattro","2");

            System.out.println(var1);
        } catch (ArithmeticException | NumberFormatException e){
            System.out.println("invalid input - please try again");
        }

    }

}
