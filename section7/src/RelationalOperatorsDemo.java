public class RelationalOperatorsDemo {

    public static void main(String[] args) {

        int num1 = 9;
        int num2 = 9;
        boolean isEqual1 = num1 == num2;

        boolean a = true;
        boolean b = false;
        boolean isEqual2 = a == b;

        System.out.println("--------------------------------");
        int num3 = 9;
        int num4 = 9;
        int num5 = 9;
//      boolean isEqual3 = num3 == num4 == num5;
        boolean isEqual3 = (num3 == num4) && (num3 == num5);

        System.out.println("--------------------------------");
        int num6 = 5;
        int num7 = 9;
        boolean notEqual1 = num6 != num7 ;

        boolean bool1 = true;
        boolean bool2 = false;
        boolean notEqual2 = bool1 != bool2 ;

        double num8 = 9;
        double num9 = 9;
        double num10 = 9;
        boolean notEqual3 = num8 != num9 ;
        boolean notEqual4 = (num8 != num9) && (num8 != num10);

        System.out.println("--------------------------------");
        int num11 = 9;
        int num12 = 5;
        double num13 = Double.NaN;
        boolean isGreaterThanOrEqual;
        isGreaterThanOrEqual = num11 >= num12;  //true
        isGreaterThanOrEqual = num11 >= num13;  //false
//      isGreaterThanOrEqual = true >= false;   // compilation error!
//      isGreaterThanOrEqual = "nine" >= "five";// compilation error!




    }

}
