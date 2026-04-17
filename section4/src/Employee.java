public class Employee {

    String firstName;
    String lastName;
    char gender;
    byte age;

    static final String EMPLOYER_NAME = "Amazon";


    public Employee(){
        this("Anakin","Skywalker",(byte) 28,'M');
        System.out.println("default constructor - creating new Employee object...");
    }

    public Employee(String firstName, String lastName, byte age, char gender){
        System.out.println("custom constructor - creating new Employee object...");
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
