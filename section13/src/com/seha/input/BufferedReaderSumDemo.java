package com.seha.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderSumDemo {

    public static void main(String[] args) throws IOException {

        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        System.out.print("please enter first numeric value:\t");
        String input1 = bufferedReader.readLine();

        System.out.print("please enter second numeric value:\t");
        String input2 = bufferedReader.readLine();

        int var1 = Integer.parseInt(input1);
        int var2 = Integer.parseInt(input2);
        int sum = var1 + var2;

        System.out.println(var1 + " + " + var2 + " = "  + sum);


        bufferedReader.close();
    }



}
