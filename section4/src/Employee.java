public class Employee {

    String firstName;
    String lastName;
    char gender;
    byte age;


    public Employee(){
        System.out.println("creating new Employee object...");
    }

    public byte getAge(){
        return age;
    }

    public char getGender(){
        return gender;
    }

}
