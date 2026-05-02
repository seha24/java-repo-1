package com.seha.generics;

import java.util.ArrayList;
import java.util.List;

public class LowerBoundWildCardDemo {

    public static void main(String[] args) {

        addNumbers(new ArrayList<>());

        System.out.println("-----------------------------------------------------");
        var numbers1 = new ArrayList<Number>();
        numbers1.add(10);
        numbers1.add(20);
        numbers1.add(30);
        numbers1.add(40);
        addNumbers(numbers1);

    }


    //Supertype or Lower Bound Wildcards
    public static void addNumbers(List<? super Integer> list){
        for (int i = 0; i < 10; i++) {
            list.add(i);
        }

        //list.add(3.3);
        list.add(3);
        System.out.println(list);
    }


}
