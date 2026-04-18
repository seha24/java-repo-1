public class StringComparisonDemo {

    public static void main(String[] args) {

        String str1 = new String("hey");
        String str2 = new String("hello");
        String str3 = new String("Hey");



        boolean b1 = str1.equals(str2);
        boolean b2 = str1.equals(str3);
        boolean b3 = str1.equals("hey");
        boolean b4 = "hey".equals(str1);
        boolean b5 = "hey".equals("hello");
        boolean b6 = str1.equalsIgnoreCase(str3);

        int i1 = str1.compareTo(str2);
        int i2 = str1.compareTo(str3);
        int i3 = str1.compareTo(str1);
        int i4 = "spring".compareTo("angular");
        int i5 = "angular".compareTo("spring");
    }
}