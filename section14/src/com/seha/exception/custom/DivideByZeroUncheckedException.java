package com.seha.exception.custom;

public class DivideByZeroUncheckedException extends RuntimeException{

    public DivideByZeroUncheckedException(){
        super();
    }


    public DivideByZeroUncheckedException(String message){
        super(message);
    }

}
