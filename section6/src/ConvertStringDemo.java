public class ConvertStringDemo {

    public static void main(String[] args) {

        int intValue = 42;
        double doubleValue = 3.14;
        boolean boolValue = true;

        String str1 = String.valueOf(intValue);
        String str2 = String.valueOf(doubleValue);
        String str3 = String.valueOf(boolValue);
        String str4 = String.valueOf('z');

        String str5 = "" + doubleValue;
        String str6 = "" + intValue;
        String str7 = "" + intValue;
        String str8 = "Pi: " + 3.14;

    }


}
