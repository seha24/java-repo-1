package com.seha.enumeration;

public class InternalEnumMethodsDemo {

    public static void main(String[] args) {

        for (PriorityEnum priorityEnum : PriorityEnum.values()) {
            String name = priorityEnum.name();
            int ordinal = priorityEnum.ordinal();
            System.out.println(name + "\t(" + ordinal + ")");

        }

        System.out.println("----------------------------------------");
        PriorityEnum low = PriorityEnum.valueOf("LOW");
        System.out.println(low.name());
        System.out.println(low.ordinal());
        System.out.println(low);
        System.out.println("----------------");
        PriorityEnum high = PriorityEnum.valueOf("HIGH");
        System.out.println(high.name());
        System.out.println(high.ordinal());
        System.out.println(high);


        System.out.println("----------------------------------------");
        PriorityEnum urgent = PriorityEnum.values()[3];
        System.out.println(urgent.name());
        System.out.println(urgent.ordinal());
        System.out.println(urgent);




    }

}
