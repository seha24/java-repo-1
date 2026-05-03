package com.seha.set;

import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

    public static void main(String[] args) {

        Set<String> countriesNames1 = new HashSet<>();
        countriesNames1.add("France");
        countriesNames1.add("Italy");
        countriesNames1.add("Germany");
        countriesNames1.add("France");
        countriesNames1.add("Canada");
        System.out.println(countriesNames1.size());
        System.out.println(countriesNames1);

        System.out.println("----------------------------");
        System.out.println(countriesNames1.contains("Canada"));
        System.out.println(countriesNames1.contains("Ireland"));

        System.out.println("is removed:\t" + countriesNames1.remove("Canada"));
        System.out.println(countriesNames1);

    }
}
