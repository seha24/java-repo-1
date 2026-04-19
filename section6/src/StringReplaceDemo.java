public class StringReplaceDemo {

    public static void main(String[] args) {

        String originalString1 = "this is the original string to use";

        String replacedString1 = originalString1.replace('s','*');
        System.out.println(replacedString1);

        String replacedString2 = originalString1.replace("original", "replaced");
        System.out.println(replacedString2);

        String replacedString3 = originalString1.replace("Original", "replaced");
        System.out.println(replacedString3);


        String originalString2 = "HAHAHAHAHAHA";
        String replacedString4 = originalString2.replace("HA", "SHI");
        System.out.println(replacedString4);


        String originalString3 = "Java is fun!";
        String replacedString5 = originalString3.replaceAll("a|o|u|i|e", "*");
        System.out.println(replacedString5);


        String originalString4 = "java javascript spring java javascript spring";
        String replacedString6 = originalString4.replaceFirst("javascript","typescript");
        System.out.println(replacedString6);

    }

}
