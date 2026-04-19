public class StringFormatDemo {

    public static void main(String[] args) {

        String message1 = "Hello, %s you have %d messages!";    //%f,%c,%b
        String messageFormatted1 = String.format(message1, "John", 10);
        String messageFormatted2 = String.format(message1, "Kate", 4);
        System.out.println(messageFormatted1);
        System.out.println(messageFormatted2);


        String message2 = "Price: $%f";
        String messageFormatted3 = String.format(message2, 99.99);
        String messageFormatted4 = String.format(message2, 28.999);
        System.out.println(messageFormatted3);
        System.out.println(messageFormatted4);


        String message3 = "Price: $%.2f";
        String messageFormatted5 = String.format(message3, 99.99);
        String messageFormatted6 = String.format(message3, 28.999);
        System.out.println(messageFormatted5);
        System.out.println(messageFormatted6);


        String message4 = "The number is %d";
        String messageFormatted7 = String.format(message4, 99);
        String messageFormatted8 = String.format(message4, 5);
        System.out.println(messageFormatted7);
        System.out.println(messageFormatted8);


        String message5 = "The number is %5d";
        String messageFormatted9 = String.format(message5, 99);
        String messageFormatted10 = String.format(message5, 5);
        System.out.println(messageFormatted9);
        System.out.println(messageFormatted10);


        String message6 = "my name is %3$s, i'm %2$d and i live in %1s";
        String messageFormatted11 = String.format(message6, "Albuquerque",52,"Walter");
        System.out.println(messageFormatted11);

    }

}
