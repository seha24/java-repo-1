public class BitwiseOperatorsDemo {

    public static void main(String[] args) {


        int var1 = 9;
        int var2 = ~var1;
        System.out.println(var2);   //-10

        System.out.println("--------------------------------");
        int var3 = 10;
        int var4 = 6;
        int var5 = var3 & var4;
        boolean bool1 = (var3 > 2) & (var4 >2);
        System.out.println(var5);   //2
        System.out.println(bool1);  //true

        System.out.println("--------------------------------");
        int var6 = 10;
        int var7 = 6;
        int var8 = var6 | var7;
        boolean bool2 = (var6 > 2) | (var7 >2);
        System.out.println(var8);   //14
        System.out.println(bool2);  //true

        System.out.println("--------------------------------");
        int var9 = 10;
        int var10 = 6;
        int var11 = var6 ^ var7;
        boolean bool3 = (var9 > 2) ^ (var10 >2);
        System.out.println(var11);  //12
        System.out.println(bool3);  //false

        System.out.println("--------------------------------");
        int var12 = 10;

        int var13 = var12 << 2;             // n = 2
        System.out.println(var13);  //40    => 10 * (2 power n) => 10 * (2 power 2) => 10 * 4 => 40

        int var14 = var12 << 3;             // n = 3
        System.out.println(var14);  //80

        System.out.println("--------------------------------");
        int var15 = 50;
        int var16 = -50;

        int var17 = var15 >> 3;
        System.out.println(var17);  //6

        int var18 = var16 >> 3;
        System.out.println(var18);  //-7

        System.out.println("--------------------------------");
        int var19 = 50;
        int var20 = var19 >>> 3;
        System.out.println(var20);  //6

        System.out.println("--------------------------------");
        int var21 = 50;
        int var22 = 3;

//      var21 &= var22;
//      var21 |= var22;
//      var21 >>= var22;
//      var21 <<= var22;
        var21 >>>= var22;


        System.out.println(var21);


    }

}
