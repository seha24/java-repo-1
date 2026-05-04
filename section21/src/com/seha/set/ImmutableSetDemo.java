package com.seha.set;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ImmutableSetDemo {

    public static void main(String[] args) {

        Set<String> countriesNames1 = new HashSet<>(Arrays.asList("Spain","France","Germany","Netherlands"));
        countriesNames1.add("Portugal");
        processSet(countriesNames1);


        Set<String> countriesNames2 = new HashSet<>(Arrays.asList("Spain","France","Germany","Netherlands"));
        countriesNames1.add("Portugal");
        //countriesNames2 = Collections.unmodifiableSet(countriesNames2);
        processSet(countriesNames2);


        Set<String> countriesNames3 = Set.of("Spain","France","Germany","Netherlands");
        //countriesNames3.add("Portugal");
        processSet(countriesNames3);

    }


    public static void processSet(Set<String> countriesNames) {
        //countriesNames.add("Sweden");

        for (var countryName : countriesNames) {
            System.out.print(countryName.toUpperCase() + "    ");
        }

        System.out.println("\n");
    }

}
