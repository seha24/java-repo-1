import java.util.Locale;

public class ChangeCaseDemo {

    public static void main(String[] args) {

        String originalString = "Java";
        String upperCaseString = originalString.toUpperCase();
        String lowerCaseString = originalString.toLowerCase();
        System.out.println(upperCaseString);
        System.out.println(lowerCaseString);


        String otherString1 = "Java@21";
        String upperOtherString1 = otherString1.toUpperCase();
        String lowerOtherString1 = otherString1.toLowerCase();
        System.out.println(upperOtherString1);
        System.out.println(lowerOtherString1);


        String germanString = "Ich möchte Java lernen";
        String germanUpperCaseString = germanString.toUpperCase(Locale.GERMAN);
        String germanLowerCaseString = germanString.toLowerCase(Locale.GERMAN);
        System.out.println(germanUpperCaseString);
        System.out.println(germanLowerCaseString);


    }

}
