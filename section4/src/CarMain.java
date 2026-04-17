public class CarMain {

    public static void main(String[] args) {

        System.out.println("static main method of CarMain class executed!");

        Car car1 = new Car();
        Car car2 = new Car();

        System.out.println(Car.NUM_OF_WHEELS);
        System.out.println(Car.numOfEngines);

    }

    static {
        System.out.println("static block of CarMain class executed!");
    }

}
