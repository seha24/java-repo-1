package com.seha.list;

import java.util.Comparator;

public class LastCharComparator implements Comparator<String> {


    @Override
    public  int compare(String obj1, String obj2) {

        char  lastChar1 = obj1.charAt(obj1.length() - 1);
        char  lastChar2 = obj2.charAt(obj2.length() - 1);

        //ascending order
        return Character.compare(lastChar1, lastChar2);

        //descending order
        //return Character.compare(lastChar2, lastChar1);
    }
}
