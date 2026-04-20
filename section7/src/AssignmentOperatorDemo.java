public class AssignmentOperatorDemo {

    public static void main(String[] args) {

        int num1, num2 ,num3, num4;
        num1 = num2 = num3 = num4 = 0;

        double doubleNumber1 = 3.14;
        double doubleNumber2 = 4.44;
        doubleNumber1 = doubleNumber2;
        System.out.println(doubleNumber1);

        doubleNumber2 = 6.87;
        System.out.println(doubleNumber1);


        Person person1 = new Person("John");
        Person person2 = new Person("Abigail");

        System.out.println("----------------------- 1 -----------------------");
        person1 = person2;
        System.out.println(person1.name);
        System.out.println(person2.name);

        System.out.println("----------------------- 2 -----------------------");
        person2.name = "Dutch";
        System.out.println(person1.name);
        System.out.println(person2.name);

        System.out.println("----------------------- 3 -----------------------");
        person1.name = "Micah";
        System.out.println(person1.name);
        System.out.println(person2.name);



    }


}
