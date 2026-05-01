package com.seha.list;

import java.util.ArrayList;
import java.util.List;

public class ArrayListForEachDemo {


    public static void main(String[] args) {

        List<String> countryNames1 = new ArrayList<>();

        countryNames1.add("Italy");
        countryNames1.add("Japan");
        countryNames1.add("Brazil");
        countryNames1.add("Germany");
        countryNames1.add("Switzerland");
        countryNames1.add("Mexico");

        for (String countryName: countryNames1) {
            System.out.println(countryName);
        }

    }

}
