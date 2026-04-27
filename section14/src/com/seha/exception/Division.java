package com.seha.exception;

public class Division {

    public double divide(String num1, String num2) throws   ArithmeticException,
                                                            NumberFormatException
    {
        int  var1 = Integer.parseInt(num1);
        int  var2 = Integer.parseInt(num2);

        return  var1 / var2;
    }

}
