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

    }

}
