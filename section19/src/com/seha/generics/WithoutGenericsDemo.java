package com.seha.generics;

import java.util.ArrayList;

public class WithoutGenericsDemo {

    public static void main(String[] args) {

        ArrayList list1 = new ArrayList();
        list1.add("hello");
        list1.add(10);
        list1.add('A');
        list1.add(false);
        list1.add(2.2);

        String obj1 = (String) list1.get(0);
        System.out.println(obj1.toUpperCase());

        System.out.println("----------------");
        int num1 = (Integer) list1.get(1);
        System.out.println(num1);

        System.out.println("----------------");
        char character1 = (Character) list1.get(2);
        System.out.println(character1);

        System.out.println("----------------");
        Boolean aBoolean1 = (Boolean) list1.get(3);
        System.out.println(aBoolean1);

        System.out.println("----------------");
        for (var element : list1){
            switch (element) {
                case String e -> {
                    System.out.print("String:\t\t\t");
                    System.out.println(e);
                }
                case Integer e -> {
                    System.out.print("Integer:\t\t");
                    System.out.println(e);
                }
                case Character e -> {
                    System.out.print("Character:\t\t");
                    System.out.println(e);
                }
                case Boolean e -> {
                    System.out.print("Boolean:\t\t");
                    System.out.println(e);
                }
                case null, default ->
                        System.out.println("not a String, not an Integer, not a Character, not a Boolean");
            }
        }

        /*
        System.out.println("----------------");
        for (var element : list1){
            if (element instanceof String e){
                System.out.print("String:\t\t\t");
                System.out.println(e);
            } else if (element instanceof Integer e){
                System.out.print("Integer:\t\t");
                System.out.println(e);
            } else if (element instanceof Character e){
                System.out.print("Character:\t\t");
                System.out.println(e);
            } else if (element instanceof Boolean e){
                System.out.print("Boolean:\t\t");
                System.out.println(e);
            } else {
                System.out.println("not a String, not an Integer, not a Character, not a Boolean");
            }
        }
        */

        System.out.println("\n\n\n");
        System.out.println("----------------------------------------------------------");
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("hello");
        list2.add("10");
        list2.add("'A'");
        list2.add("false");

        String obj2 = list2.get(0);
        System.out.println(obj2.toUpperCase());

        System.out.println("----------------");
        String strNum = list2.get(1);
        System.out.println(strNum);

        System.out.println("----------------");
        String strCharacter = list2.get(2);
        System.out.println(strCharacter);

        System.out.println("----------------");
        String strBoolean = list2.get(3);
        System.out.println(strBoolean);

    }

}
