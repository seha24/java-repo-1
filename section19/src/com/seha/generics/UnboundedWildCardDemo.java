package com.seha.generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UnboundedWildCardDemo {

    public static void main(String[] args) {

        //printList1(List.of(new Object(), new Object()));
        //printList1(new ArrayList<String>());    //compilation error (covariance unsupported)

        //printList1(new ArrayList<Object>());
        printList1(new ArrayList<>());


        System.out.println("-------------------------");
        printList2(new ArrayList<>());
        printList2(new ArrayList<String>());

        List<Integer> integers1 = Arrays.asList(1,2,3,4,5,6);
        List<String> strings1 = Arrays.asList("hello","how","are","you?");

        //printList1(integers1);
        printList2(integers1);

        //printList1(strings1);
        printList2(strings1);

    }


    public static void printList1(List<Object> list){
        for (Object obj : list){
            System.out.print(obj + "\t");
        }
        System.out.println(list.size());
    }

    public static void printList2(List<?> list){
        for (Object obj : list){
            System.out.print(obj + "|");
        }
        System.out.print("\n");
        System.out.println("size:\t" + list.size() + "\n");


    }

}
