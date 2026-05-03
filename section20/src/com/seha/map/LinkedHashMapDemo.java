package com.seha.map;

import java.util.*;

public class LinkedHashMapDemo {

    public static void main(String[] args) {

        LinkedHashMap<Integer,String> numbers1 = new LinkedHashMap<>();

        numbers1.put(15,"Madrid");numbers1.put(14,"Paris");numbers1.put(3,"Berlin");
        numbers1.put(11,"London");numbers1.put(8,"Buenos Aires");numbers1.put(12,"New Mexico");

        for (Map.Entry<Integer,String> entry : numbers1.entrySet()) {
            System.out.println(entry.getKey() + ":\t\t" + entry.getValue());
        }

        System.out.println("----------------------------------------");
        SequencedMap<Integer,String> numbersReversed1 = numbers1.reversed();

        for (Map.Entry<Integer,String> entry : numbersReversed1.entrySet()) {
            System.out.println(entry.getKey() + ":\t\t" + entry.getValue());
        }

    }

}
