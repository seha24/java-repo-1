package com.seha.exception;

import java.util.logging.Logger;

public class MultipleCatchDemo {

    private static Logger logger = Logger.getLogger(MultipleCatchDemo.class.getName());

    public static void main(String[] args) {

        //String input1 = null;
        String input2 = null;

        try {
            //input1 = input1.toUpperCase();

            input2 = "Daryl Dixon";
            logger.info(input2);
            //input2 = input2.substring(0, 4);
            input2 = input2.substring(0, 20);
            logger.info(input2);

        } catch (NullPointerException e) {
            logger.severe("NullPointerException occurred! please check your data.");
        } catch (StringIndexOutOfBoundsException | ArrayIndexOutOfBoundsException e){
            logger.severe("IndexOutOfBoundsException occurred! please check your data.");
        } catch (Exception e){
            logger.severe("Exception occurred! please check your data.");
        }

    }

}
