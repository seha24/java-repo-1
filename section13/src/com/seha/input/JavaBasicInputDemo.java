package com.seha.input;

import java.io.IOException;

public class JavaBasicInputDemo {

    public static void main(String[] args) throws IOException {

        System.out.print("please enter a value: ");
        int num = System.in.read();
        System.out.println("entered value: " + num);
        System.out.printf("entered value: %d ", num);

    }

}


