package com.seha.newapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;

public class NewDateTimeAPIDemo {

    public static void main(String[] args) {

        LocalDate localDate1 = LocalDate.now();
        LocalTime localTime1 = LocalTime.now();
        LocalDateTime localDateTime1 = LocalDateTime.now();
        ZonedDateTime zonedDateTime1 = ZonedDateTime.now();

        System.out.println(localDate1);
        System.out.println(localTime1);
        System.out.println(localDateTime1);
        System.out.println(zonedDateTime1);


        System.out.println("------------------------------------------");







    }


}
