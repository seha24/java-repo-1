package com.seha.object.demo;

public class Schüler implements Cloneable{

    private String name;
    private Kurs kurs;

    public Schüler(String name, Kurs kurs) {
        this.name = name;
        this.kurs = kurs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Kurs getKurs() {
        return kurs;
    }

    public void setKurs(Kurs kurs) {
        this.kurs = kurs;
    }

    // Deep cloning
    @Override
    public Object clone() throws CloneNotSupportedException{

        Schüler clonedSchüler = (Schüler) super.clone();
        clonedSchüler.kurs = (Kurs) kurs.clone();

        return clonedSchüler;
    }


}
