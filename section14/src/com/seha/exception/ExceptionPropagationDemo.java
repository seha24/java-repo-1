package com.seha.exception;

public class ExceptionPropagationDemo {


    public static void main(String[] args) {
        method1();

        System.out.println("main method!");
    }

    static private void method1(){

        try {
            method2();
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

    }


    static private void method2(){method3();}
    static private void method3(){method4();}
    static private void method4(){method5();}

    static private void method5(){
        throw new NullPointerException("NullPointerException occured!"); //unchecked exception
    }

}
