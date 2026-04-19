public class ParsingDemo {

    public static void main(String[] args) {

        String strInt1 = "123";
        int num1 = Integer.parseInt(strInt1);

        String strDouble1 = "123.99";
        double num2 = Double.parseDouble(strDouble1);

        String strFloat1 = "123.99";
        float num3 = Float.parseFloat(strFloat1);

        String strLong1 = "1254687922124";
        long num4 = Long.parseLong(strLong1);

        String strBoolean1 = "true";
        boolean value1 = Boolean.parseBoolean(strBoolean1);

        String strBoolean2 = "notTrue-notFalse";
        boolean value2 = Boolean.parseBoolean(strBoolean2);

        String stringObj1 = "John Marston";
        char firstChar1 = stringObj1.charAt(0);

        String stringObj2 = "Arthur Morgan";
        char[] charArray = stringObj2.toCharArray();
        char firstChar2 = charArray[0];







    }

}
