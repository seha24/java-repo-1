package com.seha.newapi;

import java.time.LocalDate;
import java.time.Period;

public class PeriodDemo {

    public static void main(String[] args) {

        LocalDate localDate1 = LocalDate.of(2030,1,2);
        LocalDate localDate2 = LocalDate.of(2030,6,20);
        LocalDate localDate3 = LocalDate.of(2035,6,20);

        System.out.println(Period.between(localDate1, localDate2));
        System.out.println(Period.between(localDate3, localDate2));


        System.out.println("---------------------------------------------");
        LocalDate localDate4 = LocalDate.now();
        Period period1 = Period.of(3,3,3);
        Period period2 = Period.ofDays(80);

        System.out.println(localDate4);
        System.out.println(localDate4.plus(period1));
        System.out.println(localDate4.plus(period2));
    }
}
