public class ContinueStatementDemo {

    public static void main(String[] args) {

        for(int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.println(i);
        }

        System.out.println("--------------------------------");

        outerForLoop:
        for (int i = 0; i < 5; i++) {

            innerForLoop:
            for (int j = 1; j < 1000; j++) {

                if(j % 2 == 0){
                    continue outerForLoop;
                }
                System.out.println(" i = " + i + " and  j = " + j);
            }
        }
    }
}
