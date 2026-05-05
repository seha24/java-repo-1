package com.seha.legacy;

import java.util.TimeZone;

public class TimeZoneIDsList {

    public static void main(String[] args) {

        String[] timeZoneIds1 = TimeZone.getAvailableIDs();

        for (var timeZone : timeZoneIds1) {
            System.out.print(timeZone + ",");
        }


    }


}
