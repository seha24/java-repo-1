package com.seha.lambda;

import java.util.function.Function;

public class FunctionDemo {

    public static void main(String[] args) {

        Function<String,String> convertStr1 = stringInput1 -> stringInput1.toUpperCase();
        System.out.println(convertStr1.apply("hello there!"));
        System.out.println("--------------");
        Function<String,Integer> getStrLength1 = stringInput1 -> stringInput1.length();
        System.out.println(getStrLength1.apply("hello there!"));
        System.out.println("--------------");
        Function<String,String> sameValue1 = Function.identity();
        String str1 = sameValue1.apply("General Kenobi!");
        System.out.println(str1);

        System.out.println("---------------------------------------");
        Function<Integer,Integer> doubleValue1 = value1 -> value1 * 2;
        Function<Integer,Integer> addThree1 = value1 -> value1 + 3;

        //chaining
        System.out.println(doubleValue1.andThen(addThree1).apply(25)); //53 = 25*2+3
        System.out.println(doubleValue1.compose(addThree1).apply(25)); //56 = (25+3)*2


    }

}
