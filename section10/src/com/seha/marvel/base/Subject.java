package com.seha.marvel.base;

public abstract class Subject {

    public int marks;
    public static final int MIN_MARKS = 8;

    //constructors
    public Subject(){}


    //concrete methods
    public int totalMarks(){
        return  20;
    }

    //abstract methods
    public abstract void teach();

    public abstract void correctExams();
}
