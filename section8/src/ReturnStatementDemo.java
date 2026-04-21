public class ReturnStatementDemo {


    public static void main(String[] args) {
        System.out.println(getStudentGrade(16));

        System.out.println("------------------------");

        int[] array1 = {2,34,56,7,8,9};
        System.out.println(fetchIndex(array1,7));
    }

    public static String getStudentGrade (int marks){

        if (marks >= 10) {
            return "passed!";
        }else {
            return "failed!";
        }
    }

    public static int fetchIndex(int[] array, int value) {

        boolean isFound = false;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                return i;
            }
        }

        return  -1;
    }


}
