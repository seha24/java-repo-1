public class ArithmeticMain {

    public static void main(String[] args) {

        // static method is invoked using its class name from another class
        int result1 = ArithmeticOperations.addition(1,1);
        System.out.println(result1);


        // static field is accessed using its class name from another class
        System.out.println(ArithmeticOperations.PI_VALUE);


        // invoke instance method of another class
        ArithmeticOperations arithmeticOperationsObj = new ArithmeticOperations();
        int result2 = arithmeticOperationsObj.sum(1,2);
        System.out.println(result2);


        // access instance field of another class
        System.out.println(arithmeticOperationsObj.piValue);

    }
}
