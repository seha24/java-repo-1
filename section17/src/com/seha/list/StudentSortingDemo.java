package com.seha.list;

import java.util.ArrayList;
import java.util.Collections;

public class StudentSortingDemo {

    public static void main(String[] args) {

        var students1 = new ArrayList<Student>();
        students1.add(new Student("Levi",123246,14)); students1.add(new Student("Erwin",25589643,15));
        students1.add(new Student("Kenny",1239875,17)); students1.add(new Student("Armin",123245,14));

        System.out.println(students1);
        System.out.println("----------------------------------------");
        Collections.sort(students1);
        System.out.println(students1);


        System.out.println("------------------------------------------------------------------------------------");


        var students2 = new ArrayList<Student>();
        students2.add(new Student("Hange",123246,18)); students2.add(new Student("Mikasa",25589643,20));
        students2.add(new Student("Annie",1239875,18)); students2.add(new Student("Sasha",123245,11));

        System.out.println(students2);
        System.out.println("----------------------------------------");
        //Collections.sort(students2, new StudentComparator());
        students2.sort(new StudentComparator());

        System.out.println(students2);


        System.out.println("------------------------------------------------------------------------------------");
        var students3 = new ArrayList<Student>();
        students3.add(new Student("Arthur",123246,20)); students3.add(new Student("Charles",25589643,15));
        students3.add(new Student("Dutch",1239875,5)); students3.add(new Student("Hosea",123245,18));

        System.out.println(students3);
        System.out.println("----------------------------------------");
        Collections.sort(students3, new StudentMarkComparator());
        //students3.sort(new StudentMarkComparator());

        System.out.println(students3);




    }

}
