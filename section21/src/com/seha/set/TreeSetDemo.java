package com.seha.set;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo {

    public static void main(String[] args) {

        //Set<String> treeSet = new TreeSet<>();
        //var treeSet = new TreeSet<String>();
        TreeSet<String> treeSet1 = new TreeSet<>();

        treeSet1.add("Spain"); treeSet1.add("Portugal"); treeSet1.add("England");
        treeSet1.add("Wales"); treeSet1.add("Scotland"); treeSet1.add("Germany");
        treeSet1.add("France");

        System.out.println(treeSet1);
        System.out.println("size:\t" + treeSet1.size());


        System.out.println("---------------------------------------");
        treeSet1.remove("France");
        System.out.println(treeSet1);


        System.out.println("---------------------------------------");
        System.out.println("size:\t" + treeSet1.size());


        System.out.println("---------------------------------------");
        String country1 = "Spain";
        System.out.printf("is %s present in the TreeSet: %b\n",country1,treeSet1.contains(country1));

        String country2 = "Belgium";
        System.out.printf("is %s present in the TreeSet: %b\n",country2,treeSet1.contains(country2));


        System.out.println("---------------------------------------");
        System.out.println("first element:\t" + treeSet1.first());
        System.out.println("last element:\t" + treeSet1.last());

        System.out.println("---------------------------------------");
        System.out.println("reversed:\t" + treeSet1.reversed());
        
    }

}
