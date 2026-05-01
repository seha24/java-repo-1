package com.seha.list;

import java.util.ArrayList;
import java.util.ListIterator;

public class ArrayListListIteratorDemo {

    public static void main(String[] args) {
        ArrayList<String> countryNames1 = new ArrayList<>();

        countryNames1.add("Italy");
        countryNames1.add("Japan");
        countryNames1.add("Brazil");
        countryNames1.add("Germany");

        ListIterator<String> listIterator = countryNames1.listIterator();

        while (listIterator.hasNext()){
            String countryName = listIterator.next();
            System.out.print(countryName + "\t\t");
        }

        System.out.println();
        System.out.println("-------------------------------------------------------------------");

        while (listIterator.hasPrevious()){
            String countryName = listIterator.previous();
            System.out.print(countryName + "\t\t");
        }

    }

}