package com.seha.set;

import java.util.LinkedHashSet;
import java.util.SequencedSet;
import java.util.Set;

public class LinkedHashSetDemo {

    public static void main(String[] args) {

        LinkedHashSet<String> countriesNames1 = new LinkedHashSet<>();
        Set<String> countriesNames2 = new LinkedHashSet<>();

        countriesNames1.add("Spain"); countriesNames1.add("Portugal"); countriesNames1.add("England");
        countriesNames1.add("Wales"); countriesNames1.add("Scotland"); countriesNames1.add("Germany");
        countriesNames1.add("France");

        countriesNames2.add("Spain"); countriesNames2.add("Portugal"); countriesNames2.add("England");

        System.out.println(countriesNames1);
        System.out.println(countriesNames2);

        for (var country : countriesNames1){
            System.out.print(country + "    ");
        }

        System.out.println("\n\n");

        SequencedSet<String> countriesNamesReversed1 = countriesNames1.reversed();
        System.out.println(countriesNamesReversed1);

        SequencedSet<String> countriesNamesReversed2 = ((LinkedHashSet<String>)countriesNames2).reversed();
        System.out.println(countriesNamesReversed2);


    }


}
