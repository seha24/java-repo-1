package com.seha.generics;

import com.seha.generics.model.Developer;
import com.seha.generics.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class UpperBoundWildCardDemo {

    public static void main(String[] args) {

        List<Employee> employees2 = List.of(new Employee(),new Employee(),new Employee(),new Employee());
        printEmployeeNames(employees2);

        List<Developer> developers2 = List.of(new Developer(),new Developer());
        printEmployeeNames(developers2);
        

    }

    public static void printEmployeeNames(List<? extends Employee> employees){
        for (Employee employee: employees){
            System.out.println(employee);
        }
    }
}
