package com.seha.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetIterationDemo {

    public static void main(String[] args) {

        Set<String> superPowers1 = new HashSet<>();

        superPowers1.add("Telekinesis"); superPowers1.add("Speed"); superPowers1.add("Invisibility");
        superPowers1.add("Teleportation"); superPowers1.add("Mind control"); superPowers1.add("Precognition");
        superPowers1.add("Time Manipulation"); superPowers1.add("Intangibility"); superPowers1.add("The force");

        for (String superPowers : superPowers1) {
            System.out.println(superPowers.toUpperCase());
        }


        System.out.println("----------------------------------------");

        Iterator<String> iterator = superPowers1.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next().toUpperCase());
        }
    }

}
