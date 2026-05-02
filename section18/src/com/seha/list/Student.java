package com.seha.list;

public class Student implements Comparable<Student>{

    String name;
    int rollNumber;
    int marks;

    public Student(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }


    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNumber=" + rollNumber +
                ", marks=" + marks +
                '}';
    }


    @Override
    public int compareTo(Student o) {
        //ascending order
        int marksComparison = Integer.compare(this.marks, o.marks);

        if (marksComparison == 0){
            return Integer.compare(this.rollNumber, o.rollNumber);
        }

        return marksComparison;


        //descending order
        //return Integer.compare(o.marks, this.marks);
    }

}
