package com.seha.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderEvenOddDemo {

    public static void main(String[] args) throws IOException {

        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        System.out.print("please enter a numeric value:   ");
        String input = bufferedReader.readLine();

        if (Integer.parseInt(input) % 2 == 0) {
            System.out.println("Even!");
        } else {
            System.out.println("Odd!");
        }


        bufferedReader.close();
    }



}
