package com.seha.main;

import java.util.Arrays;

public class AddMatricesDemo {

    public static void main(String[] args) {

    int[][] matrice1 = {    {123,45,67},
                            {12,34,567},
                            {15,67,89}
                        };

    int[][] matrice2 = {    {12,4,3},
                            {120,304,56},
                            {10,60,80}
                        };

    int[][] matrice3  = new int[3][3];

        for (int i = 0; i < matrice1.length; i++) {
            for (int j = 0; j < matrice1[i].length; j++) {
                matrice3[i][j] = matrice1[i][j] + matrice2[i][j];
            }
        }

        System.out.println(Arrays.deepToString(matrice3));

    }

}
