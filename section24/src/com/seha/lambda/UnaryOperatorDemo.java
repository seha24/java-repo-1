package com.seha.lambda;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class UnaryOperatorDemo {

    public static void main(String[] args) {

        UnaryOperator<String> convertStr1 = stringInput1 -> stringInput1.toUpperCase();
        System.out.println(convertStr1.apply("hello there!"));

        System.out.println("--------------");
        UnaryOperator<String> getStrLength1 = stringInput1 -> Integer.toString(stringInput1.length());
        System.out.println(getStrLength1.apply("hello there!"));

        System.out.println("--------------");
        UnaryOperator<String> sameValue1 = UnaryOperator.identity();
        String str1 = sameValue1.apply("General Kenobi!");
        System.out.println(str1);

        System.out.println("---------------------------------------");
        UnaryOperator<Integer> doubleValue1 = value1 -> value1 * 2;
        UnaryOperator<Integer> addThree1 = value1 -> value1 + 3;


        UnaryOperator<Integer> doubleValue2 = value1 -> value1 * 2;
        UnaryOperator<Integer> addThree2 = value1 -> value1 + 3;

        Function<Integer,Integer> unaryOperator1 = doubleValue2.andThen(addThree2);
        Function<Integer,Integer> unaryOperator2 = doubleValue2.compose(addThree2);


        //chaining
        System.out.println(doubleValue1.andThen(addThree1).apply(25)); //53 = 25*2+3
        System.out.println(doubleValue1.compose(addThree1).apply(25)); //56 = (25+3)*2
        System.out.println("--------------");
        System.out.println(unaryOperator1.apply(25));
        System.out.println(unaryOperator2.apply(25));

    }

}
