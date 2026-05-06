package com.seha.newapi;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class OffsetDateTimeDemo {

    public static void main(String[] args) {

        ZoneOffset zoneOffset1 = ZoneOffset.ofHours(5);
        ZoneOffset zoneOffset2 = ZoneOffset.ofHours(-6);

        OffsetDateTime offsetDateTime1 = OffsetDateTime.now(zoneOffset1);
        OffsetDateTime offsetDateTime2 = offsetDateTime1.withOffsetSameInstant(zoneOffset2);

        System.out.println(offsetDateTime1);
        System.out.println(offsetDateTime2);


    }


}
