package com.seha.exception;

import java.util.logging.Logger;

public class UncheckedExceptionDemo {

    private static final Logger logger = Logger.getLogger(UncheckedExceptionDemo.class.getName());

    public static void main(String[] args) {

        String input1 = "Daryl Dixon";
        logger.info(input1);
        input1 = input1.substring(0, 4);
        //input1 = input1.substring(0, 20); compilation error
        logger.info(input1);
    }

}
