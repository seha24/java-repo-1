package com.seha.newapi;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;

public class TruncatedToMethodDemo {

    public static void main(String[] args) {

        Duration duration1 = Duration
                .ofDays(98)
                .plusHours(65)
                .plusMinutes(74)
                .plusSeconds(98745);

        System.out.println(duration1); //PT2445H39M45S

        System.out.println(duration1.truncatedTo(ChronoUnit.DAYS));         //PT2424H
        System.out.println(duration1.truncatedTo(ChronoUnit.HALF_DAYS));    //PT2436H
        System.out.println(duration1.truncatedTo(ChronoUnit.HOURS));        //PT2445H
        System.out.println(duration1.truncatedTo(ChronoUnit.MINUTES));      //PT2445H39M

    }

}
