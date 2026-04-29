package com.seha.object.demo;

public class Student implements Cloneable{

    private String name;
    private Course course;


    public Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    //shallow cloning
    @Override
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}
