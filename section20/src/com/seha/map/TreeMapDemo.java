package com.seha.map;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {

    public static void main(String[] args) {
        Map<Integer,String> numbers1 = new TreeMap<>();
        //TreeMap<Integer,String> numbers2 = new TreeMap<>();
        //var numbers3 = new TreeMap<Integer,String>();

        numbers1.put(15,"Madrid");numbers1.put(14,"Paris");numbers1.put(3,"Berlin");
        numbers1.put(11,"London");numbers1.put(8,"Buenos Aires");numbers1.put(12,"New Mexico");
        numbers1.put(17,"New Delhi");numbers1.put(13,"Tokyo");numbers1.put(20,"Sydney");

        for (Map.Entry<Integer,String> number : numbers1.entrySet()) {
            System.out.println(number.getKey() + ":\t\t" + number.getValue());
        }



    }

}
