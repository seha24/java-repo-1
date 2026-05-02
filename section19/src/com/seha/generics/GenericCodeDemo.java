package com.seha.generics;

import java.util.ArrayList;

public class GenericCodeDemo {

    public static void main(String[] args) {

        GenericPair<String,Integer> stringIntPair1 = new GenericPair<>("pair1" , 10);

        //var stringIntPair2 = new GenericPair<String,Integer>("pair2" , 20);
        //var arrayList1 = new ArrayList<Integer>();
        //var arrayList2 = new ArrayList<GenericPair<Integer,Integer>>();

        //stringIntPair1.setFirst(20);  //compilation error, not a runtime exception

        String string1 = stringIntPair1.getFirst();
        Integer integer1 = stringIntPair1.getSecond();

        System.out.println(string1);
        System.out.println(integer1);

        System.out.println("---------------------------------");
        stringIntPair1.setFirst("PAIR1");
        stringIntPair1.setSecond(1);
        string1 = stringIntPair1.getFirst();
        integer1 = stringIntPair1.getSecond();
        System.out.println(string1);
        System.out.println(integer1);





    }


}
