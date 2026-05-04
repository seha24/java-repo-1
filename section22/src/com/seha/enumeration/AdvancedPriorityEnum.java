package com.seha.enumeration;

public enum AdvancedPriorityEnum {
    LOW(7),MEDIUM(5),
    HIGH(2),URGENT(1);

    private int estimatedCompletionDays;

    AdvancedPriorityEnum(int estimatedCompletionDaysConstructor){
        //this.estimatedCompletionDays = estimatedCompletionDaysConstructor;
        this.estimatedCompletionDays = estimatedCompletionDaysConstructor;
    }

    public int getEstimatedCompletionDays(){
        return estimatedCompletionDays;
    }

}
