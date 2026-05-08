package com.seha.method.reference;

import java.util.List;

public class ClassMethodReference {

    public static void main(String[] args) {

         var list1 = List.of("e1","e2","e3","e4","e5");
         list1.forEach((element) -> System.out.println(element) );


         System.out.println("---------------------------------------------");
         list1.forEach(System.out::println);

    }


}
