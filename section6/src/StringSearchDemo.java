public class StringSearchDemo {

    public static void main(String[] args) {

        String originalString = "this is the original string to use!";

        int index1 = originalString.indexOf("\u0061");
        int index2 = originalString.indexOf(97);
        int index3 = originalString.indexOf('a');
        int index4 = originalString.indexOf('!');
        int index5 = originalString.indexOf("original");
        int index6 = originalString.indexOf("@");


        boolean doesContains1 = originalString.contains("original");
        boolean doesContains2 = originalString.contains("@");


        boolean startsWith = originalString.startsWith("this");
        boolean endsWith1 = originalString.endsWith("!");
        boolean endsWith2 = originalString.endsWith("se!");
        boolean endsWith3 = originalString.endsWith("th");


        //regular expression
        boolean isMatched1 = originalString.matches(".*igi.*");

    }
}
