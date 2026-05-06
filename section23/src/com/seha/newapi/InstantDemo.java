package com.seha.newapi;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;

public class InstantDemo {

    public static void main(String[] args) {
        Instant instant1 = Instant.ofEpochSecond(987654321);
        System.out.println(instant1);
        System.out.println(Instant.now());


        System.out.println("-----------------------------------");
        LocalDateTime localDateTime1 = LocalDateTime.now();
        System.out.println(localDateTime1);


        System.out.println("-----------------------------------");
        Instant instant2 = Instant.now();
        //System.out.println(Instant.now().getEpochSecond());
        //System.out.println(Instant.now().getNano());
        System.out.println(instant2);
        System.out.println(instant2.getEpochSecond());
        System.out.println(instant2.getNano());


        System.out.println("------------------------------------");
        Duration duration1 = Duration.ofDays(5);
        //Duration duration1 = Duration.ofDays(-5);
        Duration duration2 = Duration.ofMinutes(15);
        //Duration duration2 = Duration.ofMinutes(-15);
        Duration duration3 = Duration.ofSeconds(35);
        //Duration duration3 = Duration.ofSeconds(-35);

        Duration duration4 = duration3.plus(duration1);
        System.out.println(duration4);


        System.out.println("------------------------------------");
        Instant instant3 = Instant.now();
        Duration duration5 = Duration.ofDays(7);
        Duration duration6 = Duration.ofMinutes(30);
        System.out.println(instant3);
        System.out.println(instant3.plus(duration5));
        System.out.println(instant3.minus(duration5).minus(duration6));


        System.out.println("------------------------------------");
        Instant instant4 = Instant.now();
        Instant instant5 = Instant.now().plus(Duration.ofDays(10).plusMinutes(-360000));

        System.out.println(instant4);
        System.out.println(instant5);

        System.out.println("is after:\t" + instant4.isAfter(instant5));
        System.out.println("is before:\t" + instant4.isBefore(instant5));


        System.out.println("------------------------------------");
        Instant instant6 = Instant.now();
        Instant instant7 = Instant.now().plus(Duration.ofDays(20));

        System.out.println(Duration.between(instant6, instant7));
        System.out.println(Duration.between(instant6, instant7).toNanos());

    }

}
