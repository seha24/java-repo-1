package com.seha.exception;

import java.util.logging.Logger;

public class ArrayIndexOutOfBoundsExceptionDemo {

    private static Logger logger = Logger.getLogger(ArrayIndexOutOfBoundsExceptionDemo.class.getName());


    public static void main(String[] args) {

        try {
            int[] numbers1 = {1,2,3,4,5};
            System.out.println(numbers1[5]);

        } catch (ArrayIndexOutOfBoundsException e){
            //System.out.println("out of bounds index, please try again");
            logger.severe("out of bounds index, please try again");
        }


    }

}
