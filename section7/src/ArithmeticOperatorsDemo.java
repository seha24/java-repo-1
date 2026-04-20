public class ArithmeticOperatorsDemo {

    public static void main(String[] args) {


        System.out.println("--------------------------------");
        byte num1;
        byte num2 = 5;
        byte num3 = 3;

        num1 = 5 + 3;
        //num1 = num2 + num3;   //8

        num1 = (byte) (num2 + num3);
        System.out.println(num1);



        System.out.println("--------------------------------");
        double num4;
        double num5 = 5.2115;
        byte num6 = 3;
        num4 = num5 + num6;
        System.out.println(num4);

        System.out.println("--------------------------------");
        int num7;
        double num8 = 5.2115;
        byte num9 = 3;
        num7 = (int)(num8 + num9);
        System.out.println(num7);

        System.out.println("--------------------------------");
        int result1 = 9 / 2;
        float result2 = 9 / 2.0f;

        System.out.println(result1);
        System.out.println(result2);

        System.out.println("--------------------------------");
        int result3 = 9 % 2;
        float result4 = 9 % 2.0f;

        System.out.println(result3);
        System.out.println(result4);


        System.out.println("--------------------------------");
        byte var1 = 9;
        byte var2 = 8;

        var2 = var1;
//      var2 = +var1;   //compilation error: downgrade from int to byte => fix issue with cast
        var2 = (byte) +var1;

        System.out.println(var1);
        System.out.println(var2);

        System.out.println("--------------------------------");
        byte var3 = 9;
        byte var4 = 8;

//      var4 = -var3;   //compilation error: downgrade from int to byte => fix issue with cast
        var4 = (byte) -var3;

        System.out.println(var3);
        System.out.println(var4);
        System.out.println(var4);

//      byte var5 = -(-var3);
        byte var5 = (byte) -(-var3);
        byte var6 = -(-9);

        System.out.println(var5);

        System.out.println("--------------------------------");
        int num10 = 5552;
        num10 += 3.3;   //num10 = (int) num10 + 3.3;

        int num11 = 5558;
        num11 -= 2.3;   //num10 = (int) num10 - 2.3;

        String str1 = "ARC Fives: ";
        str1 += 5555;



    }


}
