package com.seha.exception;

import java.io.FileNotFoundException;

public class CheckedExceptionPropagationDemo {

    public static void main(String[] args){
        method1();

        System.out.println("main method!");
    }

    static private void method1(){

        try {
            method2();
        } catch (NullPointerException | FileNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

    static private void method2() throws FileNotFoundException{method3();}
    static private void method3() throws FileNotFoundException{method4();}
    static private void method4() throws FileNotFoundException{method5();}

    static private void method5() throws FileNotFoundException{
        throw new FileNotFoundException("file not found!"); //checked exception
    }

}
