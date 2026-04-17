public class EmployeeMain {

    public static void main(String[] args) {

//        Employee employee1 = new Employee();
//        Employee employee2 = new Employee();

        Employee employee1 = new Employee("Marshall","D. Teach",(byte) 42,'M');
        Employee employee2 = new Employee("Nefertari","Vivi",(byte) 21,'F');

        Employee employee3 = new Employee();


    /*
        employee.age = 42;
        employee.firstName = "Marshall";
        employee.lastName = "Teach";
        employee.gender = 'M';
    */

        System.out.println(employee1.getAge());
        System.out.println(employee1.getGender());

        System.out.println(employee2.getAge());
        System.out.println(employee2.getGender());

        System.out.println(employee3.getAge());
        System.out.println(employee3.getGender());

        System.out.println(Employee.EMPLOYER_NAME);

    }

}
