package com.seha.generics;

import com.seha.generics.model.Developer;
import com.seha.generics.model.Employee;
import com.seha.generics.model.Manager;

import java.util.ArrayList;
import java.util.List;

public class CovarianceDemo {

    public static void main(String[] args) {

        Employee[] employees1 = {new Employee(),new Employee(),new Employee(),new Employee()};
        printArray1(employees1);

        Developer[] developers1 = {new Developer(),new Developer(),new Developer()};
        printArray1(developers1);

        Manager[] managers1 = {new Manager(),new Manager()};
        printArray1(managers1);

        String string1 = "string1";
        Object obj1 = string1;

        String[] stringsArray1 = {"hello","how","are","you"};
        Object[] objectsArray1 = stringsArray1;

        List<String> list1 = new ArrayList<>();
        List<Object> objects1 = new ArrayList<>();
        //objects1 = list1;   //inside collections covariance is not supported

        Number[] numbersArray1 = {1,2,3,4,5,6};
        //Object[] objectsArray2 = numbersArray1;   //covariance is supported inside arrays
        //objectsArray2[0] = "compilerNotComplainingButWeWillGetRunTimeException";

        System.out.println("----------------------------------------------------------------");
        System.out.println("\n\n");

        List<Employee> employees2 = List.of(new Employee(),new Employee(),new Employee(),new Employee());
        printArray2(employees2);

        List<Developer> developers2 = List.of(new Developer(),new Developer());
        //printArray2(developers2);   //inside collections covariance is not supported

    }


    public static void printArray1(Employee[] employees){
        for (Employee employee: employees){
            System.out.println(employee);
        }
    }


    public static void printArray2(List<Employee> employees){
        for (Employee employee: employees){
            System.out.println(employee);
        }
    }
}
