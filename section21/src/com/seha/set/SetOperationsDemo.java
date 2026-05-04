package com.seha.set;

import java.util.HashSet;
import java.util.Set;

public class SetOperationsDemo {

    public static void main(String[] args) {

        Set<Integer> hashSet1 = new HashSet<>();
        hashSet1.add(12); hashSet1.add(34); hashSet1.add(89);
        hashSet1.add(78); hashSet1.add(57);

        Set<Integer> hashSet2 = new HashSet<>();
        hashSet2.add(57); hashSet2.add(30); hashSet2.add(85);
        hashSet2.add(34); hashSet2.add(27);

        Set<Integer> hashSet3 = new HashSet<>();
        hashSet3.add(34); hashSet3.add(57); hashSet3.add(78);


        //Operation: union
        //hashSet1.addAll(hashSet2);
        //System.out.println(hashSet1);

        //Operation: intersection
        //hashSet1.retainAll(hashSet2);
        //System.out.println(hashSet1);

        //Operation: difference
        //hashSet1.removeAll(hashSet2);
        //System.out.println(hashSet1);

        //Operation: subset
        System.out.println("is hashSet2 a subset of hashSet1:\t" + hashSet1.containsAll(hashSet2));
        System.out.println("is hashSet3 a subset of hashSet1:\t" + hashSet1.containsAll(hashSet3));

    }

}
