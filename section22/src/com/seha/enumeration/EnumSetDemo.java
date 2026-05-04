package com.seha.enumeration;

import java.util.EnumSet;

public class EnumSetDemo {

    public static void main(String[] args) {

        EnumSet<Day> dayEnumSet1 = EnumSet.allOf(Day.class);

        for (Day day : dayEnumSet1) {
            System.out.println(day.name());
            System.out.println(day.ordinal());
            System.out.println("-----------------------");
        }

        System.out.print("\n\n");

        EnumSet<Day> dayEnumSet2 = EnumSet.of(Day.MONDAY,Day.SATURDAY,Day.WEDNESDAY,Day.TUESDAY);

        for (Day day : dayEnumSet2) {
            System.out.println(day.name());
            System.out.println(day.ordinal());
            System.out.println("-----------------------");
        }

        System.out.print("\n\n");

        EnumSet<Grades> passGradesEnumSet1 = EnumSet.range(Grades.A, Grades.D);
        for (Grades passGrades : passGradesEnumSet1) {
            System.out.println(passGrades.name());
            System.out.println(passGrades.ordinal());
            System.out.println("-----------------------");
        }

        System.out.print("\n\n");

        EnumSet<Grades> failedGradesEnumSet1 = EnumSet.complementOf(passGradesEnumSet1);
        for (Grades failedGrades : failedGradesEnumSet1) {
            System.out.println(failedGrades.name());
            System.out.println(failedGrades.ordinal());
            System.out.println("-----------------------");
        }



    }

}
