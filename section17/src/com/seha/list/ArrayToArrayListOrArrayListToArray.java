package com.seha.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToArrayListOrArrayListToArray {

    public static void main(String[] args) {

        var countryNames1 = new ArrayList<String>();
        countryNames1.add("Italy");countryNames1.add("Japan");countryNames1.add("Brazil");
        countryNames1.add("Germany");countryNames1.add("Switzerland");countryNames1.add("Mexico");

        String[] countryNamesArray1 =  countryNames1.toArray(new String[countryNames1.size()]);
        System.out.println(Arrays.toString(countryNamesArray1));


        System.out.println("-------------------------------------------------------------");


        List<String> countryNames2 = Arrays.asList(countryNamesArray1);
        System.out.println(countryNames2);
        

    }

}
