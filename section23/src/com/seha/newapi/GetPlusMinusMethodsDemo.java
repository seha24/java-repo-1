package com.seha.newapi;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;

public class GetPlusMinusMethodsDemo {

    public static void main(String[] args) {

        LocalDate localDate1 = LocalDate.of(2030,7,28);
        int year1 = localDate1.getYear();
        DayOfWeek week1 = localDate1.getDayOfWeek();
        Month month1 = localDate1.getMonth();
        int day1 = localDate1.getDayOfMonth();

        System.out.println(year1);
        System.out.println(week1);
        System.out.println(day1);
        System.out.println(month1);

        System.out.println("---------------------------------------");
        LocalDateTime localDateTime1 = LocalDateTime.now();
        System.out.println(localDateTime1);
        System.out.println(localDateTime1.getDayOfMonth());
        System.out.println(localDateTime1.getDayOfYear());
        System.out.println(localDateTime1.getHour());
        System.out.println(localDateTime1.getYear());


        System.out.println("---------------------------------------");
        LocalDate localDate2 = LocalDate.now();
        System.out.println(localDate2.plusDays(10 + 30 + 30));
        System.out.println(localDate2.plusMonths(3));
        System.out.println(localDate2.plusWeeks(10));

        System.out.println(localDate2.minusDays(1));
        System.out.println(localDate2.minusMonths(2));
        System.out.println(localDate2.minusYears(3));



    }


}
