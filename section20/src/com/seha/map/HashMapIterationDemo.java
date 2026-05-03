package com.seha.map;

import java.util.*;

public class HashMapIterationDemo {

    public static void main(String[] args) {

        var countryMap1 = new HashMap<String,String>();

        countryMap1.put("Spain","Madrid");
        countryMap1.put("France","Paris");
        countryMap1.put("Germany","Berlin");
        countryMap1.put("England","London");

        approach1(countryMap1);


        System.out.println("----------------------------------------------");
        var countryMap2 = new HashMap<String,String>();

        countryMap2.put("Spain","Madrid");
        countryMap2.put("France","Paris");
        countryMap2.put("Germany","Berlin");
        countryMap2.put("England","London");

        approach2(countryMap2);


        System.out.println("----------------------------------------------");
        var countryMap3 = new HashMap<String,String>();

        countryMap3.put("Spain","Madrid");
        countryMap3.put("France","Paris");
        countryMap3.put("Germany","Berlin");
        countryMap3.put("England","London");

        approach3(countryMap3);


    }


    public static void approach1(HashMap<String,String> countryMap){
        Set<String> keys = countryMap.keySet();
        Iterator<String> iterator = keys.iterator();

    /*
        for (String key : keys) {
            System.out.print(key + ":");
            System.out.println(countryMap.get(key));
         }
    */

        while (iterator.hasNext()) {
            String key = iterator.next();
            System.out.println(key + "\t:\t" + countryMap.get(key));
         }
    }


    public static void approach2(HashMap<String,String> countryMap){
        Set<Map.Entry<String,String>> entries = countryMap.entrySet();

    /*
        Iterator<Map.Entry<String,String>> iterator = entries.iterator();
        while (iterator.hasNext()) {

            Map.Entry<String,String> entry = iterator.next();

            String key = entry.getKey();
            String value = entry.getValue();

            System.out.println(key + "\t:\t" + value);

        }
    */

        for (Map.Entry<String,String> entry : entries) {
            System.out.println(entry.getKey() + "\t:\t" + entry.getValue());
        }

    }

    
    public static void approach3(HashMap<String,String> countryMap){
        Collection<String> values = countryMap.values();

        for (String value: values) {
            System.out.println(value);
        }

    }


}
