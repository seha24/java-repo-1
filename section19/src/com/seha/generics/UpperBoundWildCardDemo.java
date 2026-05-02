package com.seha.generics;

import com.seha.generics.model.Developer;
import com.seha.generics.model.Employee;
import com.seha.generics.model.Manager;

import java.util.List;

public class UpperBoundWildCardDemo {

    public static void main(String[] args) {

        List<Employee> employees1 = List.of(new Employee(),new Employee(),new Employee(),new Employee());
        printEmployeeNames(employees1);

        List<Developer> developers1 = List.of(new Developer(),new Developer());
        printEmployeeNames(developers1);

        List<Manager> managers1 = List.of(new Manager(),new Manager());
        printEmployeeNames(managers1);


    }

    //Subtype or Upper Bound Wildcards
    public static void printEmployeeNames(List<? extends Employee> employees){
        for (Employee employee: employees){
            System.out.println(employee);
        }
    }
}
