package com.seha.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamMapOperationDemo {

    public static void main(String[] args) {

        List<String> departmentList1 = new ArrayList<>();
        departmentList1.add("supply"); departmentList1.add("hr"); departmentList1.add("sales");
        departmentList1.add("marketing");departmentList1.add("logistics");

        Stream<String> stream1 = departmentList1.stream();
        stream1.map(str -> str.toUpperCase()).forEach(System.out::println);
        //stream1.map(String::toUpperCase).forEach(System.out::println);

        System.out.println("------------------------------------------");
        departmentList1.stream()
                .map(String::toUpperCase)
                .map(str -> "department of:\t" + str)
                .forEach(System.out::println);

    }
}

