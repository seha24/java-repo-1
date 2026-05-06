package com.seha.newapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ParsingDemo {

    public static void main(String[] args) {

        DateTimeFormatter dateFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter1 = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd - HH:mm:ss");

        String string1 = "2063-08-12";
        String string2 = "14:02:36";
        String string3 = "2032-04-28 - 12:54:36";

        LocalDate localDate1 = LocalDate.parse(string1, dateFormatter1);
        LocalTime localTime1 = LocalTime.parse(string2, timeFormatter1);
        LocalDateTime localDateTime1 = LocalDateTime.parse(string3, dateTimeFormatter1);

        System.out.println(localDate1);
        System.out.println(localTime1);
        System.out.println(localDateTime1);

    }
}
