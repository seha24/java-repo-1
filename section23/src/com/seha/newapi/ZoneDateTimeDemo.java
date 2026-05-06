package com.seha.newapi;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

public class ZoneDateTimeDemo {

    public static void main(String[] args) {

        ZoneId zoneId1 = ZoneId.of("Australia/Sydney");
        ZoneId zoneId2 = ZoneId.of("America/Havana");

        ZonedDateTime zonedDateTime1 = ZonedDateTime.now(zoneId1);
        ZonedDateTime zonedDateTime2 = zonedDateTime1.withZoneSameInstant(zoneId2);

        System.out.println(zonedDateTime1);
        System.out.println(zonedDateTime2);


        System.out.println("-----------------------------------------------");
        ZoneOffset zoneOffset1 = ZoneOffset.ofHours(5);
        ZoneOffset zoneOffset2 = ZoneOffset.ofHours(-6);

        ZonedDateTime zonedDateTime3 = ZonedDateTime.now(zoneOffset1);
        ZonedDateTime zonedDateTime4 = zonedDateTime3.withZoneSameInstant(zoneOffset2);

        System.out.println(zonedDateTime3);
        System.out.println(zonedDateTime4);




    }


}
