package com.seha.newapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateTimeFormatterDemo {

    public static void main(String[] args) {

        //LocalDate localDate1 = LocalDate.now();
        LocalDate localDate1 = LocalDate.of(2029,12,1);

        //LocalTime localTime1 = LocalTime.now();
        LocalTime localTime1 = LocalTime.of(19,22,56);

        //LocalDateTime localDateTime1 = LocalDateTime.now();
        LocalDateTime localDateTime1 = LocalDateTime.of(2029,12,1,
                                                    19,22,56);

        System.out.println(localDate1);
        System.out.println(localTime1);
        System.out.println(localDateTime1);


        DateTimeFormatter dateFormatter1 = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        DateTimeFormatter dateFormatter2 = DateTimeFormatter.ofPattern("yyyy/MMMM/dd");
        System.out.println(dateFormatter1.format(localDate1));
        System.out.println(dateFormatter2.format(localDate1));


        System.out.println("----------------------------------------------------");
        DateTimeFormatter timeFormatter1 = DateTimeFormatter.ofPattern("hh:mm:ss a");
        DateTimeFormatter timeFormatter2 = DateTimeFormatter.ofPattern("hh:m a");
        System.out.println(timeFormatter1.format(localTime1));
        System.out.println(timeFormatter2.format(localTime1));


        System.out.println("----------------------------------------------------");
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("dd/MMMM/yyyy hh:mm:ss a");
        DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ofPattern("dd/MMM/yyyy hh:mm a");
        System.out.println(dateTimeFormatter1.format(localDateTime1));
        System.out.println(dateTimeFormatter2.format(localDateTime1));


        System.out.println("----------------------------------------------------");
        System.out.println(localDate1.format(dateFormatter1));
        System.out.println(localDate1.format(dateFormatter2));

        System.out.println(localTime1.format(timeFormatter1));
        System.out.println(localTime1.format(timeFormatter2));

        System.out.println(localDateTime1.format(dateTimeFormatter1));
        System.out.println(localDateTime1.format(dateTimeFormatter2));


        System.out.println("----------------------------------------------------");
        System.out.println(localDate1.format(DateTimeFormatter.BASIC_ISO_DATE));
        System.out.println(localTime1.format(DateTimeFormatter.ISO_LOCAL_TIME));


        System.out.println("----------------------------------------------------");
        DateTimeFormatter dateTimeFormatter3 = DateTimeFormatter.ofPattern("d. MMMM yyyy", Locale.GERMAN);
        System.out.println(dateTimeFormatter3.format(localDate1));

    }

}
