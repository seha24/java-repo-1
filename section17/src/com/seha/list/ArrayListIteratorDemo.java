package com.seha.list;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIteratorDemo {

    public static void main(String[] args) {
        ArrayList<String> countryNames1 = new ArrayList<>();

        countryNames1.add("Italy");
        countryNames1.add("Japan");
        countryNames1.add("Brazil");
        countryNames1.add("Germany");
        countryNames1.add("Switzerland");
        countryNames1.add("Mexico");

        System.out.println(countryNames1);
        System.out.println("--------------------------------------------------");


        Iterator<String> iterator = countryNames1.iterator();

        while (iterator.hasNext()){
            String countryName = iterator.next();
            //System.out.println(countryName);

            if (countryName.equals("Brazil")){
                iterator.remove();
            }
        }

        System.out.println(countryNames1);





    }


}