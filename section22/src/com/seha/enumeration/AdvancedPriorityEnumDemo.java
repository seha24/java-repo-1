package com.seha.enumeration;

public class AdvancedPriorityEnumDemo {

    public static void main(String[] args) {

        for (AdvancedPriorityEnum advancedPriorityEnum : AdvancedPriorityEnum.values()) {
            System.out.println(advancedPriorityEnum.name());
            System.out.println(advancedPriorityEnum.ordinal());
            System.out.println(advancedPriorityEnum.name() + ":" + advancedPriorityEnum.ordinal());
            System.out.println("estimated completion days:\t" + advancedPriorityEnum.getEstimatedCompletionDays());
            System.out.println("------------------------------------------------");
        }

    }

}
