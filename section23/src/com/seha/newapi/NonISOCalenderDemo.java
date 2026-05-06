package com.seha.newapi;

import java.time.LocalDate;
import java.time.chrono.HijrahDate;
import java.time.chrono.JapaneseDate;
import java.time.chrono.MinguoDate;
import java.time.chrono.ThaiBuddhistDate;

public class NonISOCalenderDemo {

    public static void main(String[] args) {

        JapaneseDate date1 = JapaneseDate.now();
        LocalDate date2 = LocalDate.now();
        HijrahDate date3 = HijrahDate.now();

        System.out.println(date1);
        System.out.println(date2);
        System.out.println(date3);


        System.out.println("-------------------------------");
        LocalDate date4 = LocalDate.now();
        //HijrahDate date5 = HijrahDate.from(date4);
        JapaneseDate date5 = JapaneseDate.from(date4);
        System.out.println(date5);
        System.out.println(LocalDate.from(date5));
        System.out.println(HijrahDate.from(date5));
        System.out.println(ThaiBuddhistDate.from(date5));
        System.out.println(MinguoDate.from(date5));

    }

}
