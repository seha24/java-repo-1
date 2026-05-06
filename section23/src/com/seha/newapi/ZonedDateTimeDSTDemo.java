package com.seha.newapi;


import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZonedDateTimeDSTDemo {

    public static void main(String[] args) {

        //flight departure in PST
        ZonedDateTime departure1 = ZonedDateTime.of(2024, 2, 9, 22,
                0, 0, 0, ZoneId.of("America/Los_Angeles"));


        //expected arrival in NYC (assuming flight duration is 4 hours)
        ZonedDateTime arrival1 = departure1.plusHours(4)
                .withZoneSameInstant(ZoneId.of("America/New_York"));


        System.out.println("Departure (PST):\t" + departure1);
        System.out.println("Arrival (EST):\t\t" + arrival1);


        System.out.println("-----------------------------------------------------------");


        //flight departure in PST
        ZonedDateTime departure2 = ZonedDateTime.of(2024, 3, 9, 22,
                0, 0, 0, ZoneId.of("America/Los_Angeles"));


        //expected arrival in NYC (assuming flight duration is 4 hours)
        ZonedDateTime arrival2 = departure2.plusHours(4)
                .withZoneSameInstant(ZoneId.of("America/New_York"));


        System.out.println("Departure (PST):\t" + departure2);
        System.out.println("Arrival (EST):\t\t" + arrival2);

        
        /*
        Departure (PST):	2024-02-09T22:00-08:00[America/Los_Angeles]
        Arrival (EST):		2024-02-10T05:00-05:00[America/New_York]
        -----------------------------------------------------------
        Departure (PST):	2024-03-09T22:00-08:00[America/Los_Angeles]
        Arrival (EST):		2024-03-10T06:00-04:00[America/New_York]
        * */








    }

}
