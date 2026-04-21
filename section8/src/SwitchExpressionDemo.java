public class SwitchExpressionDemo {

    public static void main(String[] args) {
    /*
        String fruitName = "Apple";
        switch (fruitName){
            case "Banana"   -> System.out.println("$ 2.99 charged");
            case "Apple"    -> System.out.println("$ 2.99 charged");
            case "Grapes"   -> System.out.println("$ 3.99 charged");
            case "Mango"    -> System.out.println("$ 4.99 charged");
            default         -> System.out.println("Invalid expression!");
        }
    */

    /*
        String fruitName = "Apple";
        switch (fruitName){
            case "Banana", "Apple"  -> System.out.println("$ 2.99 charged");
            case "Grapes"           -> System.out.println("$ 3.99 charged");
            case "Mango"    -> System.out.println("$ 4.99 charged");
            default         -> System.out.println("Invalid expression!");
        }
    */


    /*
        String fruitName = "Apple";
        switch (fruitName){
            case "Banana", "Apple"  -> {
                System.out.println("$ 2.99 charged");
                System.out.println("--------------");
            }
            case "Grapes"           -> {
                System.out.println("$ 3.99 charged");
                System.out.println("--------------");
            }
            case "Mango"    -> {
                System.out.println("$ 4.99 charged");
                System.out.println("--------------");
            }
            default         -> {
                System.out.println("Invalid expression!");
                System.out.println("--------------");
            }
        }
    */

    /*
        String fruitName = "Apple";

        String output = switch (fruitName){
            case "Banana", "Apple"  -> "$ 2.99 charged";
            case "Grapes"           -> "$ 3.99 charged";
            case "Mango"    -> "$ 4.99 charged";
            default         -> "Invalid expression!";
        };
        System.out.println(output);
    */

    /*
        String fruitName = "Apple";

        String output = switch (fruitName){
            case "Banana", "Apple"  -> "$ 2.99 charged";
            case "Grapes"           -> "$ 3.99 charged";
            case "Mango"    -> "$ 4.99 charged";
            default         -> "Invalid expression!";
        };
        System.out.println(output);
    */

        
        String fruitName = "Apple";
        System.out.println("------fruit1------");
        double price = switch (fruitName){
            case "Banana", "Apple"  -> {
                System.out.println("-------Apple or Banana-------");
                System.out.println("$ 2.99 charged");
                yield 2.99;
            }
            case "Grapes"           -> {
                System.out.println("-------Grapes-------");
                System.out.println("$ 3.99 charged");
                yield 3.99;
            }
            case "Mango"    -> {
                System.out.println("-------Grapes-------");
                System.out.println("$ 4.99 charged");
                yield 4.99;
            }
            default         -> {
                System.out.println("------- :( -------");
                System.out.println("Invalid expression!");
                yield 0;
            }
        };

        System.out.println(price);


        String fruitName2 = "Grapes";
        System.out.println("------fruit2------");
        switch (fruitName2){
            case "Banana"   -> System.out.println("$ 2.99 charged");
            case "Apple"    -> System.out.println("$ 2.99 charged");
            case "Grapes"   -> System.out.println("$ 3.99 charged");
            case "Mango"    -> System.out.println("$ 4.99 charged");
            //default       -> System.out.println("Invalid expression!");
        }


    }
}
