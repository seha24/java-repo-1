package com.seha.optional;

import java.util.Optional;
import java.util.Random;

public class OptionalDemo {

    public static void main(String[] args) {

        String string1 =  greetings1();
        if (string1 != null) {
            System.out.println(string1.toUpperCase());
        } else {
            System.out.println("--1-- null");
        }

        System.out.println("------------------------------");
        Optional<String> string2 =  greetings2();
        if (string2.isPresent()) {
            System.out.println(string2.get().toUpperCase());
        }

        if (string2.isEmpty()) {
            System.out.println("--2-- null");
        }

        System.out.println("------------------------------");
        Optional<String> string3 =  greetings3();
        string3.ifPresent(s -> System.out.println(s.toUpperCase()));

    }


    public static String greetings1() {

        int var1 = new Random().nextInt();
        System.out.println(var1);

        return var1 % 2 == 0 ? "greetings1..." : null;
    }

    public static Optional<String> greetings2() {
        return new Random().nextInt() % 2 == 0 ? Optional.of("greetings2...") : Optional.empty();
    }

    public static Optional<String> greetings3() {
        int var1 = new Random().nextInt();
        System.out.println(var1);

        String str1 = null;
        if(var1 % 2 == 0) {
            str1 = "greetings3...";
        }

        return Optional.ofNullable(str1);
    }

}
