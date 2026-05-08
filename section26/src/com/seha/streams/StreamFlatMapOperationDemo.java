package com.seha.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamFlatMapOperationDemo {

    public static void main(String[] args) {

        String[] stringsArray1 = {"hello","how","are","you"};
        Stream<String> stream1 = Arrays.stream(stringsArray1);
        Stream<String[]> receivedStream1 = stream1.map(str -> str.split(""));
        receivedStream1.forEach(System.out::print); //[Ljava.lang.String;@723279cf[Ljava.lang.String;@10f87f48[Ljava.lang.String;@b4c966a[Ljava.lang.String;@2f4d3709

        System.out.println("------------------------------");

        String[] stringsArray2 = {"hello","how","are","you"};

        Stream<String> stream2 = Arrays.stream(stringsArray2);
        Stream<String[]> receivedStream2 = stream2.map(str -> str.split(""));
        receivedStream2.flatMap(Arrays::stream).forEach(System.out::print);
        //List<String> list1 = receivedStream2.flatMap(Arrays::stream).collect(Collectors.toList());
        //System.out.println(list1);

        System.out.println("\n");
        System.out.println("-----------------------------------------------------------");

        List<Person> persons1 = Arrays.asList(new Person("Jack", Arrays.asList("52447321","22786514")),
                new Person("Thomas", Arrays.asList("2807347","27877120","55127836")));

        List<List<String>> listOfListOfString1 =  persons1.stream().map(Person::getPhoneNumbers)
                                                                    .collect(Collectors.toList());
        System.out.println(listOfListOfString1);


        System.out.println("------------------------------");

        List<Person> persons2 = Arrays.asList(new Person("Jane", Arrays.asList("52447321","22786514")),
                new Person("Abigail", Arrays.asList("2807347","27877120","55127836")));

        List<String> listOfString1 =  persons2.stream().flatMap(person -> person.getPhoneNumbers().stream()).collect(Collectors.toList());
        System.out.println(listOfString1);




    }


}
