public class StringImmutableDemo {


    public static void main(String[] args) {

        String newString1 = "new string";
        newString1 = "new string is added";
        System.out.println(newString1);


        final String newString2 = "new string";
        //newString2 = "new string is added";
        System.out.println(newString2);


    }

}
