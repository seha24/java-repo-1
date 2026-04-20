public class StringConcatenationDemo {

    public static void main(String[] args) {


        System.out.println("----------------------------");
        String output1 = 4 + 2 + " goals";
        System.out.println(output1);

        System.out.println("----------------------------");
        int num1 = 4;
        int num2 = 2;
        String str1 = " goals";
        String output2 = num1 + num2 + str1;
        System.out.println(output2);

        System.out.println("----------------------------");
        int num3 = 4;
        int num4 = 2;
        String str2 = " goals";
        String output3 = num3 + (num4 + str2);
        System.out.println(output3);

        System.out.println("----------------------------");
        int num5 = 4;
        int num6 = 2;
        String str3 = " goals";
        String output4 = "" + num5 + num6 + str3;
        System.out.println(output4);

        boolean booleanValue = false;
//      String output5 = booleanValue + num5 + num6 + str3;
        String output5 = ""+ booleanValue + num5 + num6 + str3;
        String output6 = booleanValue + (num5 + num6 + str3);
        System.out.println(output5);
        System.out.println(output6);

        System.out.println("----------------------------");
        String str4 = null;
        String str5 = 6 + str4;
        String str6 = "goals" + str4;
//      String str7 = 6 + null;
        String str8 = "6" + null;

        System.out.println(str5);
        System.out.println(str6);
        System.out.println(str8);




    }

}
