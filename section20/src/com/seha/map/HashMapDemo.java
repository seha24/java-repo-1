package com.seha.map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {

        Map<String,String> countryMap1 = new HashMap<>();
        countryMap1.put("Spain","Madrid1");
        countryMap1.put("Spain","Madrid2");
        countryMap1.put("Spain","Madrid");
        countryMap1.put("France","Paris");
        countryMap1.put("Germany","Berlin");
        countryMap1.put("England","London");
        countryMap1.put(null, null);

        System.out.println(countryMap1.size());
        System.out.println(countryMap1.get("Spain"));
        System.out.println(countryMap1.remove(null));
        System.out.println(countryMap1.size());

    }

}
