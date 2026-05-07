package com.seha.lambda;

import java.util.Comparator;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;

public class BiFunctionsDemo {

    public static void main(String[] args) {

        //BiPredicate<Integer,Integer> biPredicate1 = (a,b) -> a > b;
        BiPredicate<Integer,Integer> biPredicate1 = (a,b) -> ((a+b) % 2) == 0;  //is sum even
        System.out.println("is sum even:\t" + biPredicate1.test(10,10));
        System.out.println("is sum even:\t" + biPredicate1.test(10,11));

        System.out.println("-----------------------------------------------");

        BiFunction<Double,Double,Double> biFunction1 = (a,b) -> Math.pow(a,b);
        System.out.println(biFunction1.apply(2.0,2.0));

        BiFunction<Double,Double,String> biFunction2 = (a,b) -> Double.toString(Math.pow(a,b));
        System.out.println(biFunction1.apply(2.0,2.0));


        System.out.println("-----------------------------------------------");

        BiConsumer<String,String> biConsumer1 = (str1, str2) ->
                System.out.println(str1.concat(str2).toUpperCase());

        biConsumer1.accept("Numidian ", "Prime");

        BiConsumer<String,String> biConsumer2 = (str1, str2) ->
                System.out.println(str1.concat(str2).length());

        biConsumer2.accept("Numidian ", "Prime");


        System.out.println("-----------------------------------------------");

        BinaryOperator<Double> binaryOperator1 = (a, b) -> Math.pow(a,b);
        System.out.println(binaryOperator1.apply(2.0,2.0));

        BinaryOperator<Integer> maxOperation1 = BinaryOperator.maxBy((a,b)-> Integer.compare(a,b));
        System.out.println(maxOperation1.apply(10,20));
        System.out.println("------------------------------");
        BinaryOperator<Integer> minOperation1 = BinaryOperator.minBy((a,b)-> Integer.compare(a,b));
        System.out.println(minOperation1.apply(10,20));


    }

}
