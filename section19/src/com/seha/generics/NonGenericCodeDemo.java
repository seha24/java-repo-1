package com.seha.generics;

public class NonGenericCodeDemo {

    public static void main(String[] args) {

        Pair stringIntPair1 = new Pair("pair1" , 10);

        //stringIntPair1.setFirst(20);

        String string1 = (String) stringIntPair1.getFirst();
        Integer integer1 = (Integer) stringIntPair1.getSecond();
        System.out.println(string1);
        System.out.println(integer1);






    }


}
