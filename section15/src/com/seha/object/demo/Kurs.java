package com.seha.object.demo;

public class Kurs  implements Cloneable{

    private String kursName;

    public Kurs() {}

    public Kurs(String kursName) {
        this.kursName = kursName;
    }

    public String getKursName() {
        return kursName;
    }

    public void setKursName(String kursName) {
        this.kursName = kursName;
    }


    @Override
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }
}
