package com.seha.method.reference;

public class StaticMethodReference {

    public static void main(String[] args) {

        ArithmeticOperation arithmeticOperation1 = (a,b) -> {
            System.out.printf("%d + %d = %d\n", a, b, a + b);
            return a + b;
        };
        arithmeticOperation1.operation(10,10);


        ArithmeticOperation arithmeticOperation2 = StaticMethodReference::addition;
        arithmeticOperation2.operation(20,20);

    }


    public static int addition(int a, int b){
        System.out.printf("%d + %d = %d\n", a, b, a + b);
        return a + b;
    }

}
