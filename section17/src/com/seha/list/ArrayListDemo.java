package com.seha.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<Integer> integers1 = new ArrayList<Integer>();
        List<Character> characters1 = new ArrayList<Character>();
        var doubles1 = new ArrayList<Double>();

        List<String> countryNames1 = new ArrayList<String>();
        System.out.println(countryNames1.size());

        System.out.println("---------------------------------------------------------");
        countryNames1.add("Tunisia");
        countryNames1.add("Germany");
        countryNames1.add("Austria");
        countryNames1.add("Germany");
        countryNames1.add("Switzerland");
        System.out.println(countryNames1);

        System.out.println("---------------------------------------------------------");
        countryNames1.add(2,"Spain");
        System.out.println(countryNames1);

        System.out.println("---------------------------------------------------------");
        countryNames1.set(4, "Portugal");
        System.out.println(countryNames1);

        System.out.println("---------------------------------------------------------");
        countryNames1.remove(3);
        System.out.println(countryNames1);

        System.out.println("---------------------------------------------------------");
        countryNames1.add("Tunisia");
        System.out.println(countryNames1);
        countryNames1.remove("Tunisia");
        System.out.println(countryNames1);

        System.out.println("---------------------------------------------------------");
        System.out.println(countryNames1.get(countryNames1.size() - 2));
        System.out.println(countryNames1.getFirst());
        System.out.println(countryNames1.getLast());

        System.out.println("---------------------------------------------------------");
        //var reversedCountryNames1  = countryNames1.reversed();
        List<String> reversedCountryNames1  = countryNames1.reversed();
        System.out.println("original\t" + countryNames1);
        System.out.println("reversed\t" + reversedCountryNames1);

        System.out.println("---------------------------------------------------------");
        countryNames1.clear();
        reversedCountryNames1.clear();
        System.out.println(countryNames1);
        System.out.println(reversedCountryNames1);

    }

}
