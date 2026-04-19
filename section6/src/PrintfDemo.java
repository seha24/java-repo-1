public class PrintfDemo {

    public static void main(String[] args) {
        String result1 = String.format("Name: %s, age: %d","Edward Newgate", 72);
        System.out.println(result1);

        //System.out.printf("Name: %s, age: %d","Edward Newgate", 72);
        System.out.printf("Name: %s, age: %d%n","Edward Newgate", 72);

        //System.out.printf("Price: %f", 29.99);
        //System.out.printf("Price: %.2f", 29.99);
        System.out.printf("Price: %.2f%n", 29.99);

        System.out.printf("The will of %c.%n", 'D');

        System.out.printf("Is Java fun?: %b%n", true);
    }

}
