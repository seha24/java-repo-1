package com.seha.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamFilterOperationDemo {

    public static void main(String[] args) {

        List<String> departmentList1 = new ArrayList<>();
        departmentList1.add("supply"); departmentList1.add("hr"); departmentList1.add("sales");
        departmentList1.add("marketing");departmentList1.add("logistics");
        departmentList1.add("administration");

        departmentList1.stream()
                .map(String::toUpperCase)
                .filter(str -> str.startsWith("S"))
                .forEach(System.out::println);

    }
}

