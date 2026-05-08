package com.seha.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

public class StreamReduceOperationDemo {

    public static void main(String[] args) {

        List<String> departmentList1 = new ArrayList<>();
        departmentList1.add("supply"); departmentList1.add("hr"); departmentList1.add("sales");
        departmentList1.add("marketing");

        Long count1 = departmentList1.stream().count();
        System.out.println(count1);
        System.out.println("-----------------------");
        Long count2 = departmentList1.stream().mapToLong(e -> 1L).sum();
        System.out.println(count2);

        System.out.println("--------------------------------------------------------");

        List<Integer> integersList1 = List.of(1,2,3,4,5,6,7,8,9,11,23,45,67,100);
        int result1 = integersList1.stream().filter(n -> n < 10).reduce(0,(a,b)-> a + b);
        int result2 = integersList1.stream().filter(n -> n < 10).reduce(0, Integer::sum);
        System.out.println(result1);
        System.out.println(result2);


        System.out.println("--------------------------------------------------------");
        OptionalInt maxValue1 = integersList1.stream().mapToInt(n -> n * 2).max();
        System.out.println(maxValue1.getAsInt());

        System.out.println("-----------------------");
        int sumValue1 = integersList1.stream()
                .filter(n -> n < 10)
                .filter(n -> n % 2 == 0)
                .mapToInt(n -> n).sum();
        System.out.println(sumValue1);

    }

}
