package com.seha.exception;

import java.io.*;

public class CheckedExceptionDemo {

    public static void main(String[] args) {

        try(InputStreamReader inputStreamReader = new InputStreamReader(System.in);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader))
        {
            System.out.println("please enter a value:\t");
            String input1 = bufferedReader.readLine();

            System.out.println("entered value is:\t" + input1 );
        } catch (IOException e){
            e.printStackTrace();
        }

    }

    public void readFile()  {

        try {
            FileReader fileReader = new FileReader("C:\\Users\\User\\Desktop\\files\\news.txt");
        } catch (FileNotFoundException e){
            e.printStackTrace();
        }
    }

}
