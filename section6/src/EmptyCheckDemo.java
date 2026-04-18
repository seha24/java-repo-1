public class EmptyCheckDemo {

    public static void main(String[] args) {

        String myString = "";

        boolean isEmpty = myString.isEmpty();
        int isLengthZero = myString.length();
        boolean isEqualEmpty = "".equals(myString);

        String nullString = null;
        boolean isNullEmpty = "".equals(nullString);

    }

}
