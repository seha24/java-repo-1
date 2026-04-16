public class Employee {

    String firstName;
    String lastName;
    char gender;
    byte age;


    public Employee(){
        System.out.println("default constructor - creating new Employee object...");
        this.firstName = "Charlotte";
        this.lastName = "Linlin";
        this.gender ='F';
        this.age = 65;
    }


    public Employee(String firstName, String lastName, byte age, char gender){
        System.out.println("creating new Employee object...");
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.age = age;
    }

    public byte getAge(){
        return age;
    }

    public char getGender(){
        return gender;
    }

}
