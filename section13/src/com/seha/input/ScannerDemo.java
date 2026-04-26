package com.seha.input;

import java.util.Scanner;

public class ScannerDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("please enter your name:\t");
        //String name = scanner.next();     // single word only
        String name = scanner.nextLine();

        System.out.print("please enter your age:\t");
        int age = scanner.nextInt();

        System.out.printf("name: %s, age: %d", name, age);


        scanner.close();
    }

}