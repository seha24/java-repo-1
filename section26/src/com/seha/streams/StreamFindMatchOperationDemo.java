package com.seha.streams;

import java.util.List;
import java.util.Optional;

public class StreamFindMatchOperationDemo {

    public static void main(String[] args) {

       List<Item> items1 = getItems();

       //items1.stream().allMatch(item -> item.isInStock() == true);
       boolean isAllInStock1 = items1.stream().allMatch(Item::isInStock);
       System.out.println(isAllInStock1);


       System.out.println("---------------------");
       //boolean isAnyInStock1 = items1.stream().anyMatch(item -> !item.isOnSale());
       boolean isAnyOnSale1 = items1.stream().anyMatch(Item::isOnSale);
       System.out.println(isAnyOnSale1);


       System.out.println("---------------------");
       boolean isAnyOutOfStock1 = items1.stream().anyMatch(item -> !item.isInStock());
       System.out.println(isAnyOutOfStock1);


       System.out.println("---------------------");
       boolean isPrice1 = items1.stream().noneMatch(item -> item.getPrice() >= 2000);
       boolean isPrice2 = items1.stream().noneMatch(item -> item.getPrice() > 2000);
       System.out.println(isPrice1);
       System.out.println(isPrice2);


        System.out.println("---------------------");
        Optional<Item> item1 = items1.stream().filter(item -> item.getPrice() > 100).findAny();
        System.out.println(item1);


        System.out.println("---------------------");
        Optional<Item> item2 = items1.stream().filter(item -> item.getPrice() < 1000).findFirst();
        System.out.println(item2);

    }


    private static List<Item> getItems() {
        return List.of(
                new Item("laptop", 1200, true, false),
                new Item("smartphone", 800, true, true),
                //new Item("headphones", 150, false, true),
                new Item("headphones", 150, true, true),
                new Item("camera", 2000, true, true),
                new Item("smartwatch", 300, true, false)
        );
    }

}
