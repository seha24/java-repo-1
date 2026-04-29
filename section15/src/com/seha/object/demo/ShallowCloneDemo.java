package com.seha.object.demo;

public class ShallowCloneDemo {

    public static void main(String[] args) throws CloneNotSupportedException {
        Course  course1 = new Course("Math");

        Student originalStudent = new Student("Claire", course1);
        Student clonedStudent = (Student) originalStudent.clone();

        System.out.println(originalStudent);
        System.out.println(clonedStudent);

        System.out.println(originalStudent == clonedStudent);   //false => not the same object
        System.out.println(originalStudent.getCourse() == clonedStudent.getCourse());   //true => same course1 object
                                                                                        // shallow
    }

}
