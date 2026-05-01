package com.seha.list;

import java.util.ArrayList;
import java.util.Collections;

public class StudentSortingDemo {

    public static void main(String[] args) {

        var students = new ArrayList<Student>();
        students.add(new Student("Levi",123246,14));
        students.add(new Student("Erwin",25589643,15));
        students.add(new Student("Kenny",1239875,17));
        students.add(new Student("Armin",123245,14));


        System.out.println(students);
        System.out.println("----------------------------------------");
        Collections.sort(students);
        System.out.println(students);



    }


}
