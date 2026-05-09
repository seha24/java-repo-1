package com.seha.streams;

import java.util.*;
import java.util.stream.Collectors;

public class StreamCollectOperationDemo {

    public static void main(String[] args) {

        List<String> departmentList1 = new ArrayList<>();
        departmentList1.add("supply"); departmentList1.add("hr"); departmentList1.add("sales");
        departmentList1.add("marketing"); departmentList1.add("it"); departmentList1.add("customer service");
        departmentList1.add("research & development");

        List<String> list1 = departmentList1.stream().filter(w -> w.startsWith("s"))
                                                        .collect(Collectors.toList());

        //System.out.println(list1);
        //list1.forEach(System.out::println);
        list1.forEach(s -> System.out.print(s + "\t"));


        System.out.println();
        System.out.println("----------------------------------------------------");
        Long count1 = departmentList1.stream().filter(w -> w.startsWith("s")).collect(Collectors.counting());
        System.out.println(count1);


        System.out.println("----------------------------------------------------");
        Set<String> set1 = departmentList1.stream().filter(w -> w.startsWith("s")).collect(Collectors.toSet());
        set1.forEach(System.out::println);


        System.out.println("----------------------------------------------------");
        Map<Integer,String> map1 = departmentList1.stream().filter(w -> w.startsWith("s")).collect(Collectors.toMap(String::hashCode, w->w));
        System.out.println(map1);


        System.out.println("----------------------------------------------------");
        ArrayList<String> arrayList1 = departmentList1.stream().filter(w -> w.startsWith("s")).collect(Collectors.toCollection(ArrayList::new));
        arrayList1.forEach(System.out::println);


        System.out.println("----------------------------------------------------");
        Set<String> set2 = departmentList1.stream().filter(w -> w.startsWith("s")).collect(Collectors.toCollection(TreeSet::new));
        set2.forEach(System.out::println);


    }

}
