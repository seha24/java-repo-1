package com.seha.object.demo;

import java.lang.reflect.RecordComponent;

public class RecordDemo {

    public static void main(String[] args) {

        PersonRecord personRecord1 = new PersonRecord("jon snow","lord commander");
        System.out.println(personRecord1.name());
        System.out.println(personRecord1.occupation());

        //toString is overridden, same for equals and hashCode methods
        System.out.println(personRecord1);

        System.out.println("-----------------------------------------");
        Class aClass = personRecord1.getClass();
        System.out.println("isRecord:\t" + aClass.isRecord());

        System.out.println("-----------------------------------------");
        //System.out.println(aClass.getRecordComponents());
        RecordComponent[] recordComponentsArray = aClass.getRecordComponents();

//        for( RecordComponent recordComponent : recordComponentsArray){
//            System.out.println(recordComponent);
//        }

        for( var recordComponent : recordComponentsArray){
            System.out.println(recordComponent);
        }

    }

}
