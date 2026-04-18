public class StringTrimDemo {

    public static void main(String[] args) {

        String java1 = " java ".trim();
        String java2 = "java ".trim();
        String java3 = "\n \t \r java \r".trim();
        String java4 = "\n \t  java \n \r 4";
        System.out.println(java4);


        String java5 = " ja  va ".trim();
        String java6 = " ja\n\tva ".trim();
        System.out.println(java5);
        System.out.println(java6);


        boolean isSame1 =  "java".equals("java ");
        boolean isSame2 =  "java".equals("java ".trim());


    }

}
