package com.seha.input;

import java.io.*;

public class FileReaderWithBFR {

    public static void main(String[] args) throws IOException {

        //InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        FileReader fileReader = new FileReader("C:\\Users\\User\\Desktop\\files\\news.txt");
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        String line;
        line = bufferedReader.readLine();

        while ((line = bufferedReader.readLine()) != null){
            System.out.println(line);
        }


        bufferedReader.close();
    }


}



