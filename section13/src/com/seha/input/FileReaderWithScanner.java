package com.seha.input;

import java.io.*;
import java.util.Scanner;

public class FileReaderWithScanner {

    public static void main(String[] args) throws FileNotFoundException {

        File file = new File("C:\\Users\\User\\Desktop\\files\\news.txt");
        Scanner scanner = new Scanner(file);

        while (scanner.hasNext()){
            System.out.println(scanner.nextLine());
        }

        scanner.close();
    }

}



