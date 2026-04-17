public class MethodInvocationDemo {

    public static void main(String[] args) {
        MethodInvocationDemo methodInvocationDemoObj = new MethodInvocationDemo();
        methodInvocationDemoObj.method1();

    }

    public void method1(){
        int number = 10;
        System.out.println("this is: method1");
        String output = method2();
        System.out.println(output);
    }

    public String method2(){
        String output = "hello there!";
        System.out.println("this is: method2");
        method3("see you in another life, brother");
        return output;
    }

    public void method3(String input){
        System.out.println(input);
        System.out.println("this is: method3");
        method4(10);
    }

    public void method4(int num){
        System.out.println(num);
        System.out.println("this is: method4");
    }


}
