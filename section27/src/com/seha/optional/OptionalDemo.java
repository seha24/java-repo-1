package com.seha.optional;

import java.util.NoSuchElementException;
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
        Optional<String> stringOptional1 =  greetings2();
        if (stringOptional1.isPresent()) {
            System.out.println(stringOptional1.get().toUpperCase());
        }

        if (stringOptional1.isEmpty()) {
            System.out.println("--2-- null");
        }

        System.out.println("------------------------------");
        Optional<String> stringOptional2 =  greetings3();
        stringOptional2.ifPresent(s -> System.out.println(s.toUpperCase()));
        stringOptional2.ifPresentOrElse(s -> System.out.println(s.toUpperCase()), ()-> System.out.println("--3-- null"));


        System.out.println("------------------------------");
        Optional<String> stringOptional3 =  greetings3();
        String string2 = stringOptional3.orElse("--4-- null");
        System.out.println(string2.toUpperCase());


        System.out.println("------------------------------");
        Optional<String> stringOptional4 =  greetings3();
        //String string3 = stringOptional4.orElseGet(()-> "--5-- null");
        String string3 = stringOptional4.orElseGet(OptionalDemo::returnNull);
        System.out.println(string3.toUpperCase());


        System.out.println("------------------------------");
        Optional<String> stringOptional5 =  greetings3();

        String string4 = "";
        try{
            string4 = stringOptional5.orElseThrow();
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
            string4 = "--6-- null";
        } finally {
            System.out.println(string4.toUpperCase());
        }


        System.out.println("------------------------------");
        Optional<String> stringOptional6 =  greetings3();

        String string5 = "";
        try{
            string5 = stringOptional6.orElseThrow(()-> new IllegalStateException("--7-- null"));
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println(string5.toUpperCase());
        }


        System.out.println("------------------------------");
        Optional<String> stringOptional7 =  greetings3();
        Optional<String> stringOptional8 = stringOptional7.map(str -> str.toUpperCase());
        System.out.println(stringOptional8);
        //System.out.println(stringOptional8.get());


        System.out.println("------------------------------");
        Optional<String> stringOptional9 =  greetings3();
        Optional<String> stringOptional10 = stringOptional9.filter(value -> value.length() > 5);
        System.out.println(stringOptional10);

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


    private static String returnNull(){
        return "--5-- null";
    }

}
