package com.seha.object.demo;

public record PersonRecord(String name, String occupation) {

    public static String country = "westeros";

    public PersonRecord {

        if (name == null || occupation == null) {
            throw new IllegalArgumentException();
        }
    }


}
