public class LogicalOperatorsDemo {

    public static void main(String[] args) {

        boolean isValid1;

        isValid1 = !true;
        isValid1 = !false;

        int var1 = 9;
        int var2 = 5;
        boolean isLess = !(var1 > var2);

        System.out.println("--------------------------------");
        int var4 = 9;
        int var5 = 5;

        int var6 = 9;
        int var7 = 5;

        boolean bool1 = (var4 > 5) && ((var5 = 10) > 2);
        System.out.println(bool1);
        System.out.println(var4);
        System.out.println(var5);

        boolean bool2 = (var6 < 5) && ((var7 = 4) > 2);
        System.out.println(bool2);
        System.out.println(var6);
        System.out.println(var7);

        int var8 = 9;
        int var9 = 5;
        boolean bool3 = (var8 < 5) & ((var9 = 4) > 2);
        System.out.println(bool3);
        System.out.println(var8);
        System.out.println(var9);


    }

}
