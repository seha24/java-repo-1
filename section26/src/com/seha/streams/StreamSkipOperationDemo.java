package com.seha.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamSkipOperationDemo {

    public static void main(String[] args) {

        Set<Integer> set1 = Stream.iterate(1, n -> n + 1).skip(5).limit(10).collect(Collectors.toSet());
        System.out.println(set1);

        System.out.println("---------------------------------------");
        List<Integer> list1 = Stream.iterate(1, n -> n + 1).skip(5).limit(10).collect(Collectors.toList());
        System.out.println(list1);

    }

}
