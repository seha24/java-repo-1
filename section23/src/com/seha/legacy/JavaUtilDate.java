package com.seha.legacy;

import java.util.Date;

public class JavaUtilDate {

    public static void main(String[] args) {

        Date currentDate1 = new Date();
        System.out.println(currentDate1);

        Long timeInMS1 = currentDate1.getTime();
        System.out.println(timeInMS1);


        System.out.println("----------------------------------");
        Date date1 = new Date(126,4,6); //1900+126|m-1|d
        System.out.println(date1);

        Date date2 = new Date(300,4,6,23,30,59);
        System.out.println(date2);


        System.out.println("----------------------------------");
        Date date3 = new Date(200,9,20);
        System.out.println(date3);
        Date date4 = new Date(date3.getTime() + 86400000);
        System.out.println(date4);


        System.out.println("----------------------------------");
        Date date5 = new Date(126,4,6);
        Date date6 = new Date(300,4,6,23,30,59);

        Boolean isAfter1 = date6.after(date5);
        System.out.println(isAfter1);

        Boolean isBefore1 = date6.before(date5);
        System.out.println(isBefore1);


        System.out.println("----------------------------------");
        Date currentDate2 = new Date();
        System.out.println(currentDate2);
        currentDate2.setYear(10);
        System.out.println(currentDate2);




    }

}
