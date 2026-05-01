package com.seha.list;

import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo {

    public static void main(String[] args) {

        LinkedList<Integer> numbers1 = new LinkedList<Integer>();
        LinkedList<Integer> numbers2 = new LinkedList<>();
        var numbers3 = new LinkedList<Integer>();
        List<Integer> numbers5 = new LinkedList<>();
        List<Double> doubles1 = new LinkedList<>();

        var countryNames1 = new LinkedList<String>();

        countryNames1.add("Argentina"); countryNames1.add("Spain"); countryNames1.add("France");
        countryNames1.add("Italy"); countryNames1.add("Germany"); countryNames1.add("Argentina");

        System.out.println(countryNames1);

        System.out.println("-----------------------------------------------------------");
        countryNames1.set(2, "Brazil");
        System.out.println(countryNames1);


        System.out.println("-----------------------------------------------------------");
        countryNames1.remove("Argentina");
        System.out.println(countryNames1);


        System.out.println("-----------------------------------------------------------");
        System.out.println("first element:\t" + countryNames1.getFirst());
        System.out.println("last element:\t" + countryNames1.getLast());


        System.out.println("-----------------------------------------------------------");
        LinkedList<String> countryNamesReversed1 =  countryNames1.reversed();
        System.out.println("before reverse:\t" + countryNames1);
        System.out.println("after reverse:\t" + countryNamesReversed1);



    }


}
