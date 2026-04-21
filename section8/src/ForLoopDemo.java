public class ForLoopDemo {

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {
            int result1 = 5 * i;
            System.out.println("5 * " + i + " = " + result1);
        }

        System.out.println("------------------------------------");
        for (int i = 0, j = 0; i < 10; i++, j++) {
            int result1 = 5 * i * j ;
            System.out.println("5 * " + i + " * " + j + " = " + result1);
        }

        int k = 10;
        System.out.println("------------------------------------");
        for (k--,System.out.println("---init---"); k < 20; k++,System.out.println("---update---")) {
            System.out.println("k: " + k);
        }

//        for (;;){}
//        for (;;);






    }


}
