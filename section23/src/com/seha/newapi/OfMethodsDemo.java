package com.seha.newapi;

import java.time.*;

public class OfMethodsDemo {

    public static void main(String[] args) {

        //LocalDate localDate1 = LocalDate.now();
        //LocalDate localDate1 = LocalDate.of(2040,8,22);

        LocalDate localDate1 = LocalDate.of(2040, Month.AUGUST,22);
        LocalTime localTime1 = LocalTime.of(18,30);

        //LocalDateTime localDateTime1 = LocalDateTime.of(2040, Month.AUGUST,22,18,30);
        LocalDateTime localDateTime1 = LocalDateTime.of(localDate1, localTime1);

        ZoneId zoneId1 = ZoneId.of("Australia/Sydney");
        //ZonedDateTime zonedDateTime1 = ZonedDateTime.of(LocalDate.now(),LocalTime.now(),zoneId1);
        //ZonedDateTime zonedDateTime1 = ZonedDateTime.of(localDateTime1,zoneId1);
        ZonedDateTime zonedDateTime1 = ZonedDateTime.of(2040,8,22,18,30,45,0,zoneId1);

        System.out.println(localDate1);
        System.out.println(localTime1);
        System.out.println(localDateTime1);
        System.out.println(zonedDateTime1);


        System.out.println("-------------------------------------------");
        System.out.println(LocalDate.ofEpochDay(9000));
        System.out.println(LocalDate.ofYearDay(2050,222));


    }

}
