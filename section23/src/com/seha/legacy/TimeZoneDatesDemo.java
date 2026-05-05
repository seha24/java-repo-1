package com.seha.legacy;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class TimeZoneDatesDemo {

    public static void main(String[] args) {

        SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        dateFormat1.setTimeZone(TimeZone.getTimeZone("America/Havana"));

        String currentFormattedDate1 = dateFormat1.format(new Date());
        System.out.println(currentFormattedDate1);


        System.out.println("------------------------------------------");
        SimpleDateFormat dateFormat2 = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        dateFormat2.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));

        String currentFormattedDate2 = dateFormat2.format(new Date());
        System.out.println(currentFormattedDate2);

        System.out.println("------------------------------------------");
        SimpleDateFormat dateFormat3 = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        dateFormat3.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));

        String currentFormattedDate3 = dateFormat3.format(new Date());
        System.out.println(currentFormattedDate3);


        System.out.println("------------------------------------------");
        GregorianCalendar gregorianCalendar1 = new GregorianCalendar(TimeZone.getTimeZone("Canada/Pacific"));

        int year1 = gregorianCalendar1.get(Calendar.YEAR);
        int month1 = gregorianCalendar1.get(Calendar.MONTH);
        int date1 = gregorianCalendar1.get(Calendar.DATE);
        int hourOfTheDay1 = gregorianCalendar1.get(Calendar.DAY_OF_MONTH);
        int minutesDetails1 = gregorianCalendar1.get(Calendar.MINUTE);
        int secondsDetails1 = gregorianCalendar1.get(Calendar.SECOND);
        int milliSecondsDetails1 = gregorianCalendar1.get(Calendar.MILLISECOND);

        System.out.printf("Canada/Pacific: %04d-%02d-%02d %02d:%02d:%02d:%04d%n",year1,month1,date1,hourOfTheDay1,
                minutesDetails1,secondsDetails1,milliSecondsDetails1);

    }


}
