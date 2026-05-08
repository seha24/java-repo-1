package com.seha.method.reference;

public class InstanceMethodReference {

    public static void main(String[] args) {

        ArithmeticOperation arithmeticOperation1 = (a,b) -> {
            System.out.printf("%d - %d = %d\n", a, b, a - b);
            return a - b;
        };
        arithmeticOperation1.operation(7,10);


        InstanceMethodReference instanceMethodReference1 = new InstanceMethodReference();
        ArithmeticOperation arithmeticOperation2 = instanceMethodReference1::subtraction;
        arithmeticOperation2.operation(36,20);

    }


    public int subtraction(int a, int b){
        System.out.printf("%d - %d = %d\n", a, b, a - b);
        return a - b;
    }

}
