public class EmployeeMain {

    public static void main(String[] args) {

        Employee employee = new Employee();

        employee.age = 30;
        employee.firstName = "Marshall";
        employee.lastName = "Teach";
        employee.gender = 'M';


        System.out.println(employee.getAge());
        System.out.println(employee.getGender());

    }

}
