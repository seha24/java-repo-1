public class FindTheDay {

    public static void main(String[] args) {

        String day = "Monday";
        
        if (day.equals("Monday")){
            System.out.println("it is weekday!");
        } else if (day.equals("Tuesday")) {
            System.out.println("it is weekday!");
        } else if (day.equals("Wednesday")) {
            System.out.println("it is weekday!");
        } else if (day.equals("Thursday")) {
            System.out.println("it is weekday!");
        } else if (day.equals("Friday")) {
            System.out.println("it is weekday!");
        } else if (day.equals("Saturday")) {
            System.out.println("it is weekend!");
        } else if (day.equals("Sunday")) {
            System.out.println("it is weekend!");
        } else {
            System.out.println("Invalid input!");
        }

        System.out.println("---------------------------------");

        if (day.equals("Monday")
                || day.equals("Tuesday")
                || day.equals("Wednesday")
                || day.equals("Thursday")
                || day.equals("Friday")
        ){
            System.out.println("it is weekday!");
        } else if (day.equals("Saturday")
                || day.equals("Sunday")
        ){
            System.out.println("it is weekend!");
        } else {
            System.out.println("Invalid input!");
        }


    }

}
