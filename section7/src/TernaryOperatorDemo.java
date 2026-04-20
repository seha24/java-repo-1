public class TernaryOperatorDemo {


    public static void main(String[] args) {

        int var1 = 10;
        int var2 = 21;

        int max = (var1 > var2) ? var1 : var2;
        System.out.println(max);

        boolean isEven1 = (var1 % 2 == 0) ? true : false;
        System.out.println(isEven1);

        boolean isEven2 = (var2 % 2 == 0) ? true : false;
        System.out.println(isEven2);

    }

}
