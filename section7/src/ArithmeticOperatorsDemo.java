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

        System.out.println("--------------------------------");
        int var7 = 45;
        int var8 = 45;
        int var9 = 0;
        int var10 = 0;

        var9 = var7++ + 5;
        var10 = ++var8 + 5;

        System.out.println(var9);
        System.out.println(var10);

        System.out.println("--------------------------------");
        int var11 = 9;
        var11 = var11++;
        System.out.println(var11);

        int var12 = 9;
        var12 = ++var12;
        System.out.println(var12);

        int var13 = 9;
        var13 = var13++ + var13;    // => E[9 + 10:Memory] => E: 9 + 10 => 19
        System.out.println(var13);

        int var14 = 9;
        var14 = ++var14 + var14++;  // => E[10:Memory + 10:Memory] => var14 in Memory[11] => E: 10 + 10 => 20
        System.out.println(var14);

        int var15 = 9;
        var15 = ++var15 + ++var15;  // => E[10:Memory + 11:Memory] => var15 in Memory[11] => E: 10 + 11 => 21
        System.out.println(var15);

        int var16 = 9;
        var16 = var16++ + var16++;  // => E[9 + 10:Memory] => var16 in Memory[11] => E: 9 + 10 => 19
        System.out.println(var16);




    }


}
