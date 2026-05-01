package com.seha.list;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListIteration {

    public static void main(String[] args) {

        var countryNames1 = new LinkedList<String>();

        countryNames1.add("Argentina"); countryNames1.add("Spain"); countryNames1.add("France");
        countryNames1.add("Italy"); countryNames1.add("Germany");

        for(var countryName: countryNames1){
            System.out.print(countryName.toUpperCase() + "\t\t");
        }


        System.out.println();
        System.out.println("-------------------------------------------------------------------");
        Iterator<String> iterator1= countryNames1.iterator();
        while (iterator1.hasNext()){
            System.out.print(iterator1.next().toUpperCase() + "\t\t");
        }


        System.out.println();
        System.out.println("-------------------------------------------------------------------");
        ListIterator<String> iterator2= countryNames1.listIterator();
        while (iterator2.hasNext()){
            System.out.print(iterator2.next().toUpperCase() + "\t\t");
        }

        System.out.println();

        while (iterator2.hasPrevious()){
            System.out.print(iterator2.previous().toLowerCase() + "\t\t");
        }

    }


}
