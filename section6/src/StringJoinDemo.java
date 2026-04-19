public class StringJoinDemo {

    public static void main(String[] args) {

        String result1 = String.join(",", "java","javascript","typescript","jenkins","gitlab");
        System.out.println(result1);

        String result2 = String.join("", "java","javascript","typescript","jenkins","gitlab");
        System.out.println(result2);


    }

}
