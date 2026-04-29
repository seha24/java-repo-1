package com.seha.object.demo;

public class StringDemo {


    public static void main(String[] args) {

        String str1 = new String("John Marston");
        String str2 = new String("John Marston");
        String str3 = str1;

        System.out.println(str1.toString());
        System.out.println(str2);


        System.out.println("--------------- same hashcode ----------------");
        System.out.println("hashcode:\t" + str1.hashCode());
        System.out.println("hashcode:\t" + str2.hashCode());
        System.out.println("hashcode:\t" + str3.hashCode());

        System.out.println();
        System.out.println("--------------- same hashcode, different objects ----------------");
        System.out.println("same content:\t\t\t" + str1.equals(str2));
        System.out.println("same memory address:\t" + (str1 == str2));

        System.out.println();
        System.out.println("--------------- same hashcode, same objects ----------------");
        System.out.println("same content:\t\t\t" + str1.equals(str3));
        System.out.println("same memory address:\t" + (str1 == str3));

    }

}
