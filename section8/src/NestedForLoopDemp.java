public class NestedForLoopDemp {

    public static void main(String[] args) {

        for (int i = 0; i <= 10; i++) {

            for (int j = 0; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + i * j);
            }
            System.out.println("----------------------------");
        }

        int rows = 10;
        for (int i = 0; i <= rows ; i++) {
            for (int j = 0; j <= i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }


    }


}
