package com.seha.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableListDemo {

    public static void main(String[] args) {

        List<Integer> accountsNumbers1 = new ArrayList<>();
        accountsNumbers1.add(123321457);
        accountsNumbers1.add(124565328);
        accountsNumbers1.add(465783544);
        accountsNumbers1.add(122854356);
        //make it immutable (1)
        accountsNumbers1 = Collections.unmodifiableList(accountsNumbers1);


        List<Integer> accountsNumbers2;
        //make it immutable (2)
        accountsNumbers2= List.of(123321457,124565328,465783544,465783544);


        //not immutable
        var accountsNumbers3 = new ArrayList<>(accountsNumbers2);
        addTenDollars(accountsNumbers3);
        System.out.println("---------------------------------------------");


        addTenDollars(accountsNumbers1);
        System.out.println("---------------------------------------------");
        addTenDollars(accountsNumbers2);

    }

    private static List<Integer> addTenDollars(List<Integer> accountsNumbers){
        //accountsNumbers.add(125478982);

        for (var accountsNumber : accountsNumbers) {
            System.out.println("ten dollars are added into account:\t" + accountsNumber);
        }
        return accountsNumbers;
    }

}
