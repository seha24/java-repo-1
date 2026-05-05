package com.seha.legacy;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateFormattingDemo {

    public static void main(String[] args) throws ParseException {

        Date currentDate1 = new Date();
        System.out.println("default format:\t" + currentDate1);
        //SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //SimpleDateFormat dateFormat1 = new SimpleDateFormat("yy-MM-dd HH:mm:ss");
        //SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MMM-dd HH:mm:ss");
        SimpleDateFormat dateFormat1 = new SimpleDateFormat("yyyy-MMMM-dd HH:mm:ss");
        String formattedDate1= dateFormat1.format(currentDate1);
        System.out.println("formatted date:\t" + formattedDate1);


        System.out.println("------------------------------------------");
        Date currentDate2 = new Date();
        System.out.println("default format:\t" + currentDate2);
        SimpleDateFormat dateFormat2 = new SimpleDateFormat("dd/MM/yyyy");
        String formattedDate2= dateFormat2.format(currentDate2);
        System.out.println("formatted date:\t" + formattedDate2);


        System.out.println("------------------------------------------");
        String strDate1 = "2030-11-30 16:45:00";
        SimpleDateFormat dateFormat3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date parsedDate1 = dateFormat3.parse(strDate1);
        System.out.println(parsedDate1);



    }




}
