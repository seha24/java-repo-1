package com.seha.app;

//import com.seha.model.Vehicle;
//import com.seha.model.Employee;
import com.seha.model.*;

import com.seha.service.VehicleService;

//import com.seha.utility.MyConstants;
import static com.seha.utility.MyConstants.SHIPPING_COST;
import static com.seha.utility.MyConstants.TAX_RATE;
import static com.seha.utility.MyConstants.calculateTotalCost;
import static java.lang.Math.PI;

import java.util.Arrays;

public class MainClass {

    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();

        // com.seha.model.Employee employee1 = new com.seha.model.Employee();
        Employee employee1 = new Employee();

        VehicleService vehicleService1 = new VehicleService();

        String input1 = new String("input1");
        Integer num1;
        Arrays array;

        //System.out.println(MyConstants.TAX_RATE);
        //System.out.println(MyConstants.SHIPPING_COST);

        System.out.println(TAX_RATE);
        System.out.println(SHIPPING_COST);
        System.out.println(calculateTotalCost(29.99));

        //System.out.println(Math.PI);
        System.out.println(PI);

        Class1 model1 = new Class1();
        com.seha.service.Class1 service1 = new com.seha.service.Class1();

        //System.out.println("----------------------------------------------");
        //MyOuterClass.MyInnerClass myInnerClass = new MyOuterClass.MyInnerClass();
        //myInnerClass.display();


        System.out.println("----------------------------------------------");
        AccessModifiersDemo accessModifiersDemo = new AccessModifiersDemo();

        accessModifiersDemo.protectedVar1 = 10;
        accessModifiersDemo.protectedMethod();

        accessModifiersDemo.publicVar1 = 10;
        accessModifiersDemo.publicMethod();

        accessModifiersDemo.defaultVar1 = 10;
        accessModifiersDemo.defaultMethod();

        System.out.println("----------------------------------------------");
/*
        Person person1 = new Person();
        person1.firstName = "Alan";
        person1.lastName = "Wake";
        person1.age = 38;
        person1.salary = 9999.99;
*/

        Person person2 = new Person("Nathan","Drake",34, 0.0);

        Person person3 = new Person();
        person3.setFirstName("Alan");
        person3.setLastName("Wake");
        person3.setAge(38);
        person3.setSalary(9999.99);


        Person person4 = new Person();
        person4.setFirstName("Isaac");
        person4.setLastName("Netero");
        //person4.setAge(110);
        person4.setAge(99);
        person4.setSalary(0.1);

        Person person5 = new Person();
        person5.setFirstName("Beocca");
        person5.setLastName(null);
        person5.setAge(54);
        person5.setSalary(50.50);
        System.out.println(person5.getFirstName());
        System.out.println(person5.getLastName());



    }

}
