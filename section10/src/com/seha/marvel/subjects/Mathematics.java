package com.seha.marvel.subjects;

import com.seha.marvel.base.Subject;

public class Mathematics extends Subject {


    @Override
    public void teach() {
        System.out.println("teaching mathematics...");
    }

    @Override
    public void correctExams() {
        System.out.println("correcting mathematics exams...");
    }


}
