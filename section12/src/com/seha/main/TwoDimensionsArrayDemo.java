package com.seha.main;

import java.util.Arrays;

public class TwoDimensionsArrayDemo {

    public static void main(String[] args) {
        System.out.println();

        int totalStudents = 3;
        int totalSubjects = 4;

        String[][] studentsMarks = new String[totalStudents][totalSubjects + 1];
        studentsMarks[0][0] = "Kate";
        studentsMarks[0][1] = "15";
        studentsMarks[0][2] = "12";
        studentsMarks[0][3] = "16";
        studentsMarks[0][4] = "18";

        studentsMarks[1][0] = "Maggie";
        studentsMarks[1][1] = "16";
        studentsMarks[1][2] = "17";
        studentsMarks[1][3] = "20";
        studentsMarks[1][4] = "13";

        studentsMarks[2][0] = "Carol";
        studentsMarks[2][1] = "17";
        studentsMarks[2][2] = "14";
        studentsMarks[2][3] = "19";
        studentsMarks[2][4] = "11";

        System.out.println(Arrays.deepToString(studentsMarks));
        System.out.println("----------------------------------");


        for (String[] studentMarks : studentsMarks){
            for (String marks : studentMarks){
                System.out.print(marks + "|");
            }
            System.out.println();
        }

        System.out.println("----------------------------------");

        for (int i = 0; i < studentsMarks.length; i++) {
            for (int j = 0; j <studentsMarks[i].length ; j++) {
                System.out.print(studentsMarks[i][j] + "|");
            }
            System.out.println();
        }

    }

}
