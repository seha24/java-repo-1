package com.seha.newapi;

import java.time.ZoneId;
import java.util.Set;

public class ZoneIdListDemo {

    public static void main(String[] args) {

        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        for (var zoneId : zoneIds) {
            System.out.print(zoneId + ",");
        }

    }

}
