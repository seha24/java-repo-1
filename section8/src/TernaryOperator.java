public class TernaryOperator {

    public static void main(String[] args) {

        int var1 = 10, var2;
    /*
        if(var1 > 5){
            var2 = 20;
        }else{
            var2 = 50;
        }

        System.out.println(var2);
    */

        System.out.println(var2 = (var1 > 5) ? 20 : 50);
        add(var1, (var1 > 5) ? 20 : 50);

    }

    public static void add(int x, int y){
        System.out.println(x + y);
    }

}
