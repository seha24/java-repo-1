public class PrecedenceAssociativityDemo {

    public static void main(String[] args) {

        int var1 = 10 - 10 * 10;
        System.out.println(var1);

        int var2 = (10 - 10) * 10;
        System.out.println(var2);

        int var3 = 10 * 10 / 3;
        System.out.println(var3);

        int var4 = 10 * (10 / 3);
        System.out.println(var4);


    }


}
