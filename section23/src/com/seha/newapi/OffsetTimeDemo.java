package com.seha.newapi;

import java.time.OffsetTime;
import java.time.ZoneOffset;

public class OffsetTimeDemo {

    public static void main(String[] args) {

        OffsetTime offsetTime1 = OffsetTime.of(16,35,22,
                0, ZoneOffset.ofHours(8));


        System.out.println(offsetTime1);

        int hour1 = offsetTime1.getHour();
        int minute1 = offsetTime1.getMinute();
        int second1 = offsetTime1.getSecond();
        ZoneOffset zoneOffset1 = offsetTime1.getOffset();

        System.out.println(hour1);
        System.out.println(minute1);
        System.out.println(second1);

        System.out.println(zoneOffset1);
        System.out.println(offsetTime1.plusHours(2));

        OffsetTime offsetTime2 = offsetTime1.plusHours(10);
        System.out.println(offsetTime1.isAfter(offsetTime2));
        System.out.println(offsetTime1.isBefore(offsetTime2));

    }

}
