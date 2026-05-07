package com.seha.lambda;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.function.Supplier;

public class SupplierDemo {

    public static void main(String[] args) {

        Supplier<Integer> supplierGetCurrentMonth = () -> LocalDate.now().getMonthValue();
        System.out.println("month:\t" + supplierGetCurrentMonth.get());

        Supplier<Integer> supplierGetDayOfMonth = () -> LocalDate.now().getDayOfMonth();
        System.out.println("day of month:\t" + supplierGetDayOfMonth.get());

        Supplier<LocalDateTime> supplierDateTime1 = () -> LocalDateTime.now();
        System.out.println(supplierDateTime1.get());
        System.out.println("---------------------");
        Supplier<LocalDateTime> supplierDateTime2 = LocalDateTime::now;
        System.out.println(supplierDateTime2.get());

    }

}
