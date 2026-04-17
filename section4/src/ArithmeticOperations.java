public class ArithmeticOperations {

    double piValue = 3.14;
    static final double PI_VALUE = 3.14;


    public static void main(String[] args) {

        // static method is invoked inside a static method
        int result1 = addition(1,2);
        System.out.println(result1);

        // instance method can't be invoked inside a static method
        // int result2 = sum(1,2);

        // solution: inside a static method, create an object to access the instance method
        ArithmeticOperations arithmeticOperationsObj = new ArithmeticOperations();
        int result3 = arithmeticOperationsObj.sum(1,2);
        System.out.println(result3);

        // inside static method, static field can be accessed
        System.out.println(PI_VALUE);

        // inside static method, instance field can't be accessed
        // System.out.println(piValue);

        // solution: inside a static method, use object reference to access the instance field
        System.out.println(arithmeticOperationsObj.piValue);

    }

    public int sum(int num1, int num2){
        // inside instance method, instance field can be accessed
        System.out.println(piValue);

        // inside instance method, static field can also be accessed
        System.out.println(PI_VALUE);

        // inside instance method, we can invoke another instance method
        printInfoSum();

        // inside instance method, we can invoke another static method
        printInfoAddition();

        return num1 + num2;
    }


    public static int addition(int num1, int num2){

        // inside static method, we can't invoke another instance method
        //printInfoSum();

        // inside static method, we can invoke another static method
        printInfoAddition();

        return num1 + num2;
    }


    public void printInfoSum(){
        System.out.println("Sum operation being executed...");
    }

    public static void printInfoAddition(){
        System.out.println("Addition operation being executed...");
    }
}





