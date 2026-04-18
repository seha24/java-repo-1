public class InternMethodDemo {

    public static void main(String[] args) {

        String obj1 = "hello";
        String obj2 = new String("hello").intern();

        System.out.println(obj1 == obj2);   //true

        System.out.println("-------------------------");

        String s1 = "hello";
        String s2 = new String("hello");
        System.out.println(s1 == s2);   //false


        String s3 = s2.intern();

        System.out.println(s1 == s3);   //true
        System.out.println(s1 == s2);   //false



    }

}
