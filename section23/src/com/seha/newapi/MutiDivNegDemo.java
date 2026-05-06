package com.seha.newapi;

import java.time.Duration;
import java.time.Period;

public class MutiDivNegDemo {

    public static void main(String[] args) {

        Duration duration1 = Duration.ofMinutes(45);
        System.out.println(duration1);
        System.out.println(duration1.multipliedBy(3));
        System.out.println(duration1.dividedBy(3));
        System.out.println(duration1.negated());


        System.out.println("-------------------------------------------");
        Period period1 = Period.ofDays(17);
        System.out.println(period1);
        System.out.println(period1.multipliedBy(3));
        System.out.println(period1.negated());

    }
}
