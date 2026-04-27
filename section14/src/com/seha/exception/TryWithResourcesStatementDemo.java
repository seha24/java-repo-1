package com.seha.exception;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;

public class TryWithResourcesStatementDemo {

    private static final Logger logger = Logger.getLogger(TryWithResourcesStatementDemo.class.getName());


    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("please enter a number:\t");
            int number = scanner.nextInt();
            System.out.println("number: " + number);

        } catch (InputMismatchException e) {
            //} catch (Exception e) {
            //System.out.println(e.getCause());
            //System.out.println(e.getStackTrace());
            //e.printStackTrace();

            //System.out.println("please try again - provide numeric input only");
            logger.severe("please try again - provide numeric input only");

        }
    }
}


