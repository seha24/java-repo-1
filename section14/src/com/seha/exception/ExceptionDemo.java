package com.seha.exception;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;

public class ExceptionDemo {

    private static Logger logger = Logger.getLogger(ExceptionDemo.class.getName());


    public static void main(String[] args) {

        boolean notValid = true;

        while (notValid){
            try {
                Scanner scanner = new Scanner(System.in);

                System.out.print("please enter a number:\t");
                int number = scanner.nextInt();

                notValid = false;

                System.out.println("number: " + number);

                scanner.close();
                System.out.println("scanner closed!");

            //} catch (InputMismatchException e) {
            } catch (Exception e) {
                //System.out.println(e.getCause());
                //System.out.println(e.getStackTrace());
                //e.printStackTrace();

                //System.out.println("please try again - provide numeric input only");
                logger.severe("please try again - provide numeric input only");
            }

        }

    }

}
