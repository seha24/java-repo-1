public class ConcatMethodDemo {

    public static void main(String[] args) {

        String obj1 = "Hello";
        //obj1 += " there!";
        obj1 = obj1 + " " + "there!";
        System.out.println(obj1);


        String obj2 = "Hello";
        //obj2 = obj2.concat(" there!");
        obj2 = obj2.concat(" ").concat("there!");
        System.out.println(obj2);

        String emptyStringObj = "";
        String nullStringObj = null;
    }

}
