package com.seha.lambda;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateDemo {

    public static void main(String[] args) {

        Predicate<Integer> isEven1 = (Integer number) -> {
            if ((number % 2) == 0) {
                return true;
            } else {
                return false;
            }
        };

        System.out.println(isEven1.test(20));
        System.out.println(isEven1.test(3));

        System.out.println("-----------------------------------");
        Predicate<Integer> isEven2 = (number) -> number % 2 == 0;
        System.out.println(isEven2.test(20));
        System.out.println(isEven2.test(3));

        System.out.println("-----------------------------------");
        //Predicate<Integer> isGreaterThan50 = (number) -> number >= 50;
        Predicate<Integer> isGreaterThan50 = number -> number >= 50;
        System.out.println(isGreaterThan50.test(20));
        System.out.println(isGreaterThan50.test(60));


        //chaining multiple predicates
        System.out.println("-----------------------------------");
        System.out.println("number is even AND greater than 50:");
        System.out.println(isEven2.and(isGreaterThan50).test(20));
        System.out.println(isEven2.and(isGreaterThan50).test(60));
        System.out.println(isEven2.and(isGreaterThan50).test(83));
        System.out.println("-----------------------------------");
        System.out.println("number is even OR greater than 50:");
        System.out.println(isEven2.or(isGreaterThan50).test(20));
        System.out.println(isEven2.or(isGreaterThan50).test(60));
        System.out.println(isEven2.or(isGreaterThan50).test(83));
        System.out.println(isEven2.or(isGreaterThan50).test(3));


        //negate output
        System.out.println("-----------------------------------");
        System.out.println("negate output:");
        System.out.println(isEven2.negate().test(20));
        System.out.println(isEven2.negate().test(3));


        System.out.println("-----------------------------------");
        Predicate<Integer> isOdd1= Predicate.not(isEven2);
        System.out.println("number is odd:");
        System.out.println(isOdd1.test(20));
        System.out.println(isOdd1.test(3));
        System.out.println("---------------");
        System.out.println(Predicate.not(isEven2).test(20));
        System.out.println(Predicate.not(isEven2).test(3));


        System.out.println("-----------------------------------");
        System.out.println("String object is equal:");
        System.out.println(Predicate.isEqual("oldString").test("newString"));
        System.out.println(Predicate.isEqual("oldString").test("oldString"));
        System.out.println("---------------");
        Predicate<String> predicate1 = Predicate.isEqual("person1");
        System.out.println(predicate1.test("person2"));
        System.out.println(predicate1.test("person1"));


        System.out.println("-----------------------------------");
        List<Integer> list1 = Arrays.asList(1,2,3,4,56,7,8,9,10,58,88);
        List<Integer> isEvenList1 = list1.stream().filter(isEven2).collect(Collectors.toList());
        System.out.println(isEvenList1);

        List<Integer> isEvAndGrThan50List1 = list1.stream().filter(isEven2.and(isGreaterThan50)).collect(Collectors.toList());
        System.out.println(isEvAndGrThan50List1);

        List<Integer> isEvenList2 = list1.stream().filter(number -> number % 2 == 0).collect(Collectors.toList());
        System.out.println(isEvenList2);

    }

}
