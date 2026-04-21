public class CanVote {

    public static void main(String[] args) {

        boolean isCitizen = true;
        int age = 20;

        if ((age > 18) && isCitizen)
        {
            System.out.println("you can vote");
        } else {
            System.out.println("you can't vote");
        }

    }


}
