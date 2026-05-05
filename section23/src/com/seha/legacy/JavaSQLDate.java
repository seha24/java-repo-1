package com.seha.legacy;

import java.sql.Date;

public class JavaSQLDate {

    public static void main(String[] args) {

        Date currentDate1 = new Date(System.currentTimeMillis());
        java.util.Date currentDate2 = new java.util.Date(System.currentTimeMillis());

        System.out.println(currentDate1);
        System.out.println(currentDate2);





    }

}
