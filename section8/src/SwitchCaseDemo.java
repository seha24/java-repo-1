public class SwitchCaseDemo {

    public static void main(String[] args) {
        /*
        String fruitName = "Apple";

        switch (fruitName){
            case "Banana":
                System.out.println("$ 1.99 charged");
                //break;
                break;
            case "Apple":
                System.out.println("$ 2.99 charged");
                break;
            case "Grapes":
                System.out.println("$ 3.99 charged");
                break;
            case "Mango":
                System.out.println("$ 4.99 charged");
                break;
            default:
                System.out.println("Invalid expression!");
                break;
        }
        */

        /*
        String fruitName = "Apple";

        switch (fruitName){
            case "Banana":
            case "Apple":
                System.out.println("$ 2.99 charged");
                break;
            case "Grapes":
                System.out.println("$ 3.99 charged");
                break;
            case "Mango":
                System.out.println("$ 4.99 charged");
                break;
            default:
                System.out.println("Invalid expression!");
                break;
        }
        */

        String fruitName = "Strawberry";

        switch (fruitName){
            case "Banana":
            case "Apple":
                System.out.println("$ 2.99 charged");
                break;

            default:
                System.out.println("Invalid expression!");
                //break;

            case "Grapes":
                System.out.println("$ 3.99 charged");
                //break;
            case "Mango":
                System.out.println("$ 4.99 charged");
                break;

        }

    }

}
