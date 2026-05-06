package com.seha.lambda;

public class LambdaExpressionDemo {

    public static void main(String[] args) {

        Hello hello1 = ()-> System.out.println("hello! ---1---");
        Hello hello2 = ()-> System.out.println("hello! ---2---");

        process(hello1);
        process(hello2);

        process(()-> System.out.println("hello! ---3---"));

        System.out.println("---------------------------------------------------");
        ArithmeticsOperation addition = (a,b) -> a + b;
        System.out.println(addition.operation(5,4));

        ArithmeticsOperation subtraction = (a,b) -> a - b;
        System.out.println(subtraction.operation(5,4));

        ArithmeticsOperation multiplication = (a,b) -> a * b;
        System.out.println(multiplication.operation(5,4));

        ArithmeticsOperation division = (a,b) -> a / b;
        System.out.println(division.operation(5,4));




    }


    public static void process(Hello h){
        h.greeting();
    }


}
