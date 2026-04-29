package com.seha.object.demo;

import java.util.Objects;

public class Person implements Cloneable{

    private String name;
    private int age;
    private char gender;
    private int cin;

    public Person() {

    }

    public Person(String name, int age, char gender, int cin) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.cin = cin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public int getCin() {
        return cin;
    }

    public void setCin(int cin) {
        this.cin = cin;
    }

    @Override
    public int hashCode(){
        return Objects.hash(name,age,gender,cin);
    }


    @Override
    public boolean equals(Object obj){
        Person person = (Person) obj;

        if (this == obj){
            return true;

        } else if ((obj == null) || (this.getClass() != obj.getClass())) {
            return false;

        } else return (
                //(this.name).equals(person.getName()))
                Objects.equals(name, person.getName())
                //&& (this.age == person.getAge())
                && (age == person.getAge())
                //&& (this.gender == person.getGender())
                && (gender == person.getGender())
                //&& (this.cin == person.getCin());
                && (cin == person.getCin())
        );
    }

    @Override
    public String toString() {
        /*
        return "name:\t" + name +"\n"
                + "age:\t" + age +"\n"
                + "gender:\t" + gender +"\n"
                + "cin:\t" + cin +"\n"
        ;
        */

        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", cin=" + cin +
                '}'
        ;

    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("object is being destroyed...");
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return  super.clone();
    }


}
