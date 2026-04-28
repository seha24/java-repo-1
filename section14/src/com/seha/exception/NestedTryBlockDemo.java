package com.seha.exception;

public class NestedTryBlockDemo {


    public static void main(String[] args) {

        try{
            nestedTryBlock();
        } catch (Exception e) {
            System.out.println("---man method--- \t message: " + e.getMessage());
        }

    }

    static void nestedTryBlock() {
        try {
            System.out.println("---try1--- \t Outer try block: Start");

            try {
                System.out.println("---try2--- \t Inner try block: Start");

                // Simulating an arithmetic exception
                int result = 10 / 0;

                System.out.println("---try2--- \t Inner try block: End");

            } catch (ArithmeticException e) {
                System.out.println("---try2--- \t ArithmeticException caught in inner try block: " + e.getMessage());

            } finally {
                System.out.println("---try2--- \t Inner try block: Finally block");
            }

            System.out.println("---try1--- \t Outer try block: End");

        } catch (ArithmeticException e) {
            System.out.println("---try1--- \t ArithmeticException caught in outer try block: " + e.getMessage());
        } finally {
            System.out.println("---try1--- \t Outer try block: Finally block");
        }
    }

}
