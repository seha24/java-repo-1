package com.seha.legacy;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class CalendarDemo {

    public static void main(String[] args) {

        Calendar currentDate1 = Calendar.getInstance();
        System.out.println(currentDate1);
        Date currentDateObj1 = currentDate1.getTime();
        System.out.println(currentDateObj1);

        System.out.println("------------------------------------");
        GregorianCalendar currentDate2 = new GregorianCalendar();
        Date currentDateObj2 = currentDate2.getTime();
        System.out.println(currentDateObj2);

        System.out.println("------------------------------------");
        //GregorianCalendar currentDate3 = new GregorianCalendar(2035,1,25);
        GregorianCalendar currentDate3 = new GregorianCalendar(2035,Calendar.FEBRUARY,25);
        Date currentDateObj3 = currentDate3.getTime();
        System.out.println(currentDateObj3);

        int year1 = currentDate3.get(Calendar.YEAR);
        int month1 = currentDate3.get(Calendar.MONTH);
        int date1 = currentDate3.get(Calendar.DATE);
        int hourOfTheDay1 = currentDate3.get(Calendar.DAY_OF_MONTH);
        int minutesDetails1 = currentDate3.get(Calendar.MINUTE);
        int secondsDetails1 = currentDate3.get(Calendar.SECOND);
        int milliSecondsDetails1 = currentDate3.get(Calendar.MILLISECOND);

        System.out.printf("%04d-%02d-%02d %02d:%02d:%02d:%04d%n",year1,month1,date1,hourOfTheDay1,
                minutesDetails1,secondsDetails1,milliSecondsDetails1);

        currentDate3.set(Calendar.YEAR, 2040);
        currentDate3.set(Calendar.MONTH, Calendar.MARCH);
        currentDate3.set(Calendar.DATE, 20);

        Date currentDateObj4 = currentDate3.getTime();
        System.out.println(currentDateObj4);


        System.out.println("------------------------------------");
        GregorianCalendar currentDate5 = new GregorianCalendar();
        //Date currentDateObj5 = currentDate5.getTime();

        SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        //String formattedDate1= dateFormat1.format(currentDateObj5);
        String formattedDate1= dateFormat1.format(currentDate5.getTime());

        System.out.println(formattedDate1 );


        System.out.println("------------------------------------");
        GregorianCalendar currentDate6 = new GregorianCalendar();
        System.out.println(currentDate6.getTime());
        currentDate6.add(Calendar.YEAR,10);
        currentDate6.add(Calendar.HOUR,-4);
        System.out.println(currentDate6.getTime());

        System.out.println("------------------------------------");
        GregorianCalendar currentDate7 = new GregorianCalendar();
        int currentYear = currentDate7.get(Calendar.YEAR);
        boolean isLeapYear;

        for (int i = 0; i < 35; i++) {
            isLeapYear = currentDate7.isLeapYear(currentYear + i);
            System.out.println("is "+ (currentYear + i) + " leap year:" + isLeapYear);
        }

    }

}
