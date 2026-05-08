package com.seha.method.reference;

public class ConstructorReference {

    public static void main(String[] args) {

        ProductInterface productInterface1 = (name,price) -> new Product(name,price);
        Product product1 = productInterface1.getProduct("phone",499.99f);
        System.out.println(product1);


        System.out.println("----------------------------------");
        ProductInterface productInterface2 = Product::new;
        Product product2 = productInterface2.getProduct("laptop",1499.99f);
        System.out.println(product2);

    }

}
