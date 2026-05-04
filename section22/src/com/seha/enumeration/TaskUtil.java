package com.seha.enumeration;

public class TaskUtil {

    public static int getEstimatedCompletionTime(PriorityEnum priority) {
        return switch (priority){
            case PriorityEnum.LOW -> 7;
            case MEDIUM -> 5;
            case HIGH -> 3;
            case URGENT -> 1;
        };


    }






/*
    public static int getEstimatedCompletionTime(int priority) {
        return switch (priority){
            case Priority.LOW -> 7;
            case Priority.MEDIUM -> 5;
            case Priority.HIGH -> 3;
            case Priority.URGENT -> 1;
            default -> throw new IllegalStateException("Unexpected value: " + priority);
        };
    }
*/


}
