package com.seha.main;

import java.util.Arrays;

public class ThreeDimensionsArray {


    public static void main(String[] args) {
        System.out.println();

        int numberOfStudents = 3;
        int totalSemesters = 6;
        int subjects = 4;


        int[][][] allStudentMarks1 = new int[numberOfStudents][totalSemesters][subjects];

        int[][] student1Marks = {

                                {12,18,16,19},
                                {19,10,14,17},
                                {11,14,16,20},
                                {13,12,16,15},
                                {15,18,16,13},
                                {14,19,15,12}
        };

        int[][] student2Marks = {

                                {10,18,16,19},
                                {14,9,11,15},
                                {15,11,15,19},
                                {12,12,16,15},
                                {17,17,16,11},
                                {18,14,11,19}
        };

        int[][] student3Marks = {

                                {12,16,14,17},
                                {19,12,14,11},
                                {14,11,15,19},
                                {14,12,16,15},
                                {18,17,16,11},
                                {11,15,16,10}
        };


        allStudentMarks1[0] = student1Marks;
        allStudentMarks1[1] = student2Marks;
        allStudentMarks1[2] = student3Marks;


        //System.out.println(Arrays.deepToString(allStudentMarks));

        for (int[][] studentMarks : allStudentMarks1){
            System.out.println(Arrays.deepToString(studentMarks));
        }

        System.out.println("---------------------------------------------------------------------------------");

        //3-6-4
        int[][][] allStudentMarks2 = {  {   {12,18,16,19},{19,10,14,17},{19,10,14,17},
                                            {19,10,14,17},{19,10,14,17},{19,10,14,17}
                                        },

                                        {   {19,10,14,17},{19,10,14,17},{19,10,14,17},
                                            {19,10,14,17},{19,10,14,17},{19,10,14,17}
                                        },

                                        {   {19,10,14,17},{19,10,14,17},{19,10,14,17},
                                            {19,10,14,17},{19,10,14,17},{19,10,14,17}
                                        }

        };

        for (int[][] studentMarks : allStudentMarks2){
            System.out.println(Arrays.deepToString(studentMarks));
        }

    }

}
