public class LocalVariablesDemo {

    int var1;

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {
            int var1 = 5 * i;
            System.out.println("5 * " + i + " = " + var1);
        }
        //  System.out.println(var1);

        int number = 10;

        if (number > 0) {
            int square = 0;
            square = number * number;
            System.out.println("The square of " + number + " is " + square);
        } else {
            // System.out.println(square);
            int absoluteValue = -1 * number;
            System.out.println("The absolute value of " + number + " is " + absoluteValue);
        }
        //System.out.println(square);

    }






    public void method1(){

        int var1 = 10;
        System.out.println(var1);
    }

    public  void method2() {
        int var1 = 2;

        switch (var1) {
            case 1:
                System.out.println("Odd number");
                // System.out.println(i); // Compilation error as i is never declared
                break;
            case 2:
                int i = var1; // local variable i declared first time
                System.out.println(i);
                System.out.println("Even number");
                break;
            default:
                i = 10; // local variable i can be accessed as it is declared in case 2
                System.out.println(i);
                System.out.println("Invalid number");
                break;
        }
        //System.out.println(i);
    }

}
