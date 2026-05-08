package com.seha.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class StreamCreationDemo {

    public static void main(String[] args) {

        List<String> departmentList1 = new ArrayList<>();
        departmentList1.add("supply"); departmentList1.add("hr");
        departmentList1.add("sales"); departmentList1.add("marketing");

        Stream<String> departmentStream1 = departmentList1.stream();
        departmentStream1.forEach(department -> System.out.println(department));
        //departmentStream1.forEach(System.out::println); // stream has already been operated upon or closed


        System.out.println("--------------------------------------------------");
        Stream.of("e1","e2","e3","e4","e5","e6").forEach(System.out::println);


        System.out.println("--------------------------------------------------");
        Stream<String> parallelStream1 = departmentList1.parallelStream();
        parallelStream1.forEach(System.out::println);


        System.out.println("--------------------------------------------------");
        List<String> departmentList2 = new ArrayList<>();
        departmentList2.add("supply"); departmentList2.add("hr"); departmentList2.add("sales");
        departmentList2.add("marketing"); departmentList2.add("finance"); departmentList2.add("logistics");

        Stream<String> departmentStream2 = departmentList2.stream();
        Stream<String> parallelStream2 = departmentStream2.parallel();
        parallelStream2.forEach(System.out::println);


        System.out.println("--------------------------------------------------");
        String[] strArray1 = {"hello","how","are","you","good","day","see","you","later"};
        Stream<String> stream1 =  Arrays.stream(strArray1);
        Stream<String> stream2 =  Arrays.stream(strArray1,0,2);
        stream2.forEach(System.out::println);


        System.out.println("--------------------------------------------------");
        Stream<String> emptyStream1 = Stream.empty();
        emptyStream1 = stream1.filter(str -> str.length() >= 4);
        emptyStream1.forEach(System.out::println);


        //System.out.println("--------------------------------------------------");
        //generate infinite stream
        //Stream.generate(new Random()::nextInt).forEach(System.out::println);
        //Stream.iterate(3, n -> n + 3).forEach(System.out::println);

    }

}
