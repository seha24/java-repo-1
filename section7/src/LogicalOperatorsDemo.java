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

        System.out.println("--------------------------------");
        int var10 = 9;
        int var11 = 5;
        boolean bool4 = (var10 > 5) || ((var11 = 4) > 2);
        System.out.println(bool4);
        System.out.println(var10);
        System.out.println(var11);

        int var12 = 9;
        int var13 = 5;
        boolean bool5 = (var12 > 5) | ((var13 = 4) > 2);
        System.out.println(bool5);
        System.out.println(var12);
        System.out.println(var13);


        System.out.println("--------------------------------");
        int var14 = 9;
        int var15 = 5;
        boolean bool6 = (var14 > 5) ^ (var15 > 2);  // true  ^ true  => false
        boolean bool7 = (var14 < 5) ^ (var15 < 2);  // false ^ false => false
        boolean bool8 = (var14 > 5) ^ (var15 < 2);  // true  ^ false => true
        boolean bool9 = (var14 < 5) ^ (var15 > 2);  // false ^ true  => true


        System.out.println("--------------------------------");
        boolean bool10 = true;
        boolean bool11 = true;
        boolean bool12 = true;
        boolean bool13 = true;
        boolean bool14 = true;
        boolean bool15 = true;

        bool10 &= true;         // bool10 = bool10 & true       =>   true & true        => true
        bool11 &= false;        // bool11 = bool11 & false      =>   true & false       => false

        bool12 |= true;         // bool12 = bool12 | true       =>   true | true        => true
        bool13 |= false;        // bool13 = bool13 | false      =>   true | false       => true

        bool14 ^= true;         // bool14 = bool14 ^ true       =>   true ^ true        => false
        bool15 ^= false;        // bool15 = bool15 ^ false      =>   true ^ false       => true


    }

}
