package com.seha.newapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;

public class ToAndAtMethodsDemo {

    public static void main(String[] args) {

        LocalDateTime localDateTime1 = LocalDateTime.of(2040, Month.AUGUST,22,18,30);
        System.out.println(localDateTime1);

        LocalDate localDate1 = localDateTime1.toLocalDate();
        LocalTime localTime1 = localDateTime1.toLocalTime();

        System.out.println(localDate1);
        System.out.println(localTime1);


        System.out.println("--------------------------------------------------");
        LocalDate localDate2 = LocalDate.of(2040,10,15);
        System.out.println(localDate2);
        LocalDateTime localDateTime2 = localDate2.atStartOfDay();
        System.out.println(localDateTime2);


        System.out.println("--------------------------------------------------");
        LocalDate localDate3 = LocalDate.of(2040,10,15);
        LocalDateTime localDateTime3 = localDate3.atTime(15,45);
        System.out.println(localDateTime3);


    }


}
