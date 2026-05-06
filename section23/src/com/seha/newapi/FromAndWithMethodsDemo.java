package com.seha.newapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class FromAndWithMethodsDemo {

    public static void main(String[] args) {

        LocalDateTime localDateTime1 = LocalDateTime.of(2040, Month.AUGUST,22,18,30);
        System.out.println(localDateTime1);

        LocalDate derivedDate1 = LocalDate.from(localDateTime1);
        LocalTime derivedTime1 = LocalTime.from(localDateTime1);

        System.out.println(derivedDate1);
        System.out.println(derivedTime1);


        System.out.println("---------------------------------------------------");
        //LocalDateTime localDateTime2 = localDateTime1.withYear(2050);
        //LocalDateTime localDateTime2 = localDateTime1.withMonth(1);
        LocalDateTime localDateTime2 = localDateTime1.withMonth(1).withYear(2050);
        System.out.println(localDateTime1); //localDateTime1: immutable can't be changed
        System.out.println(localDateTime2);

    }

}
