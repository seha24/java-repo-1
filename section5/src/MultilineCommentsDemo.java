public class MultilineCommentsDemo {

    /*
        Based on business requirements, the end user is allowed to retry a maximum of 3 login attempts.
        Using the below constant, the same is going to be controlled.
        If the requirement changes, then change the below value
     */
    static final int MAX_RETRY_ATTEMPTS = 3;

    public static void main(String[] args) {
        MultilineCommentsDemo multilineCommentsDemoObj = new MultilineCommentsDemo();
        double totalArea= multilineCommentsDemoObj.calculateRectArea(20,/*10*/ 23.999);
        System.out.println(totalArea);
    }

    /*
        This method calculates the area of the rectangle based on given length and width.
        The logic it is going to have is multiply two given input method arguments and return
        the same to the caller
     */
    public double calculateRectArea(double length, double width){
        return length * width;
    }
}
