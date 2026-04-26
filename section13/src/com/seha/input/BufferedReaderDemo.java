package com.seha.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderDemo {

    public static void main(String[] args) throws IOException {

        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        //System.out.print("please enter a value: ");
        //int num1 = bufferedReader.read();
        //System.out.println("entered value: " + num1);

        System.out.print("please enter a value: ");
        String input = bufferedReader.readLine();
        System.out.println("entered value: " + input);


        bufferedReader.close();
    }


}
