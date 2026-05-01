package com.seha.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortingDemo {

    public static void main(String[] args) {

        List<Integer> numbers1 = new ArrayList<>();

        numbers1.add(10);numbers1.add(-10);numbers1.add(22);numbers1.add(-11);
        numbers1.add(26);numbers1.add(88);numbers1.add(-35);numbers1.add(0);

        System.out.println(numbers1);

        System.out.println("-------------------------------------");
        Collections.sort(numbers1);
        //numbers1.sort(Comparator.naturalOrder());
        System.out.println(numbers1);

        System.out.println("-------------------------------------");
        Collections.sort(numbers1, Comparator.reverseOrder());
        //numbers1.sort(Comparator.reverseOrder());
        System.out.println(numbers1);


        System.out.println("------------------------------------------------------------------");

        var countryNames1 = new ArrayList<String>();

        countryNames1.add("Italy");countryNames1.add("Japan");countryNames1.add("Brazil");
        countryNames1.add("Germany");countryNames1.add("Switzerland");countryNames1.add("Mexico");

        System.out.println(countryNames1);

        System.out.println("-------------------------------------");
        //Collections.sort(countryNames1);
        countryNames1.sort(Comparator.naturalOrder());
        System.out.println(countryNames1);

        System.out.println("-------------------------------------");
        //Collections.sort(countryNames1, Comparator.reverseOrder());
        countryNames1.sort(Comparator.reverseOrder());
        System.out.println(countryNames1);


        System.out.println("------------------------------------------------------------------");

        var countryNames2 = new ArrayList<String>();

        countryNames2.add("USA");countryNames2.add("Japan");countryNames2.add("England");
        countryNames2.add("Germany");countryNames2.add("Switzerland");countryNames2.add("Mexico");

        System.out.println(countryNames2);

        System.out.println("-------------------------------------");
        Collections.sort(countryNames2, new LastCharComparator());
        //countryNames2.sort(new LastCharComparator());
        System.out.println(countryNames2);


    }

}
