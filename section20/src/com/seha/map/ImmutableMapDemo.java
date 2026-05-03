package com.seha.map;

import java.util.*;

public class ImmutableMapDemo {

    public static void main(String[] args) {

        Map<Integer,String> numbers1 = Map.of(  15,"Madrid",14,"Paris",
                                                3,"Berlin",11,"London",
                                                8,"Buenos Aires",12,"New Mexico");

        processMap(numbers1);


        System.out.println("\n\n\n");

        Map<Integer,String> numbers2 = Map.ofEntries(   Map.entry(15,"Madrid"),Map.entry(14,"Paris"),
                                                        Map.entry(3,"Berlin"), Map.entry(11,"London"),
                                                        Map.entry(8,"Buenos Aires"),
                                                        Map.entry(12,"New Mexico"));
        processMap(numbers2);



        /*
        numbers1.put(15,"Madrid");numbers1.put(14,"Paris");numbers1.put(3,"Berlin");
        numbers1.put(11,"London");numbers1.put(8,"Buenos Aires");numbers1.put(12,"New Mexico");
        */

    }

    public static void processMap(Map<Integer,String> map){
        //map.put(20,"Dublin"); //map.remove(11); //map.put(11, "Vienna");

        Set<Integer> keys = map.keySet();
        for (var key: keys){
            System.out.println(key + ":\t\t" + map.get(key));
        }


        System.out.println("---------------------------------------------");

        for (var entry: map.entrySet()){
            System.out.println(entry.getKey() + ":\t\t" + entry.getValue());
        }


        System.out.println("---------------------------------------------");

        Iterator<Integer> iterator = keys.iterator();
        while (iterator.hasNext()) {
            Integer key = iterator.next();
            System.out.println(key + ":\t\t" + map.get(key));
        }

    }

}
