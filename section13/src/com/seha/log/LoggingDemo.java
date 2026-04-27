package com.seha.log;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingDemo {

    private static Logger logger = Logger.getLogger(LoggingDemo.class.getName());

    public static void main(String[] args) {

        //logger.info("this is info level logging");
        //logger.log(Level.INFO, "this is info level logging");

        //logger.setLevel(Level.WARNING);
        logger.setLevel(Level.SEVERE);
        //logger.setLevel(Level.INFO);

        System.out.println("-----");
        logger.info("this is info level logging");
        System.out.println("-----");
        logger.log(Level.WARNING, "this is warning level logging");
        logger.severe("this is severe level logging");

    }

}
