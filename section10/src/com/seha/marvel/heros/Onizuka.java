package com.seha.marvel.heros;

import com.seha.marvel.subjects.Mathematics;

public class Onizuka {

    public static void main(String[] args) {
        Mathematics onizuka = new Mathematics();

        System.out.println();
        onizuka.teach();
        onizuka.correctExams();
        Onizuka.helpsStudents();

    }

    private static void helpsStudents(){
        System.out.println("fix students problems");
    }

}
