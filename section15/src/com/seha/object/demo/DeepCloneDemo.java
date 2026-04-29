package com.seha.object.demo;

public class DeepCloneDemo {

    public static void main(String[] args) throws CloneNotSupportedException {

        Kurs kurs1 = new Kurs("Math");

        Schüler originalSchüler = new Schüler("Jonas", kurs1);
        Schüler clonedSchüler = (Schüler) originalSchüler.clone();

        System.out.println(originalSchüler == clonedSchüler);   //false
        System.out.println(originalSchüler.getKurs() == clonedSchüler.getKurs());   //false => deep cloning

    }

}
