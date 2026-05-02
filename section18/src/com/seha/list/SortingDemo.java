package com.seha.list;

import java.util.*;

public class SortingDemo {

    public static void main(String[] args) {

        List<Integer> numbers1 = new LinkedList<>();

        numbers1.add(10);numbers1.add(-10);numbers1.add(22);numbers1.add(-11);
        numbers1.add(26);numbers1.add(88);numbers1.add(-35);numbers1.add(0);

        System.out.println(numbers1);

        System.out.println("-------------------------------------");
        Collections.sort(numbers1);
        //numbers1.sort(Comparator.naturalOrder());
        System.out.println(numbers1);

        System.out.println("-------------------------------------");
        Collections.sort(numbers1, Comparator.reverseOrder());
        //numbers1.sort(Comparator.reverseOrder());
        System.out.println(numbers1);


        System.out.println("------------------------------------------------------------------");

        var countryNames1 = new LinkedList<String>();

        countryNames1.add("Italy");countryNames1.add("Japan");countryNames1.add("Brazil");
        countryNames1.add("Germany");countryNames1.add("Switzerland");countryNames1.add("Mexico");

        System.out.println(countryNames1);

        System.out.println("-------------------------------------");
        //Collections.sort(countryNames1);
        countryNames1.sort(Comparator.naturalOrder());
        System.out.println(countryNames1);

        System.out.println("-------------------------------------");
        //Collections.sort(countryNames1, Comparator.reverseOrder());
        countryNames1.sort(Comparator.reverseOrder());
        System.out.println(countryNames1);


        System.out.println("------------------------------------------------------------------");

        var countryNames2 = new LinkedList<String>();

        countryNames2.add("USA");countryNames2.add("Japan");countryNames2.add("England");
        countryNames2.add("Germany");countryNames2.add("Switzerland");countryNames2.add("Mexico");

        System.out.println(countryNames2);

        System.out.println("-------------------------------------");
        //Collections.sort(countryNames2, new LastCharComparator());
        countryNames2.sort(new LastCharComparator());
        System.out.println(countryNames2);

        System.out.print("\n\n\n\n");

        var students1 = new LinkedList<Student>();
        students1.add(new Student("Levi",123246,14)); students1.add(new Student("Erwin",25589643,15));
        students1.add(new Student("Kenny",1239875,17)); students1.add(new Student("Armin",123245,14));

        System.out.println(students1);
        System.out.println("----------------------------------------");
        Collections.sort(students1);

        System.out.println(students1);


        System.out.println("------------------------------------------------------------------------------------");
        var students2 = new LinkedList<Student>();
        students2.add(new Student("Hange",123246,18)); students2.add(new Student("Mikasa",25589643,20));
        students2.add(new Student("Annie",1239875,18)); students2.add(new Student("Sasha",123245,11));

        System.out.println(students2);
        System.out.println("----------------------------------------");
        //Collections.sort(students2, new StudentComparator());
        students2.sort(new StudentComparator());

        System.out.println(students2);


        System.out.println("------------------------------------------------------------------------------------");
        var students3 = new LinkedList<Student>();
        students3.add(new Student("Arthur",123246,20)); students3.add(new Student("Charles",25589643,15));
        students3.add(new Student("Dutch",1239875,5)); students3.add(new Student("Hosea",123245,18));

        System.out.println(students3);
        System.out.println("----------------------------------------");
        Collections.sort(students3, new StudentMarkComparator());
        //students3.sort(new StudentMarkComparator());

        System.out.println(students3);


    }

}