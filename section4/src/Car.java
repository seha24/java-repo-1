public class Car {

    String model;
    String color;
    char horsePower;

    static final byte NUM_OF_WHEELS = 4;
    static  byte numOfEngines;

    // instance initialization block
    {
        System.out.println("instance block of Car class executed! - new Car object being created...");
    }


    // static initialization block
    static {
        numOfEngines = 1;
        System.out.println("static block of Car class executed!");
    }


    public Car(){

    }

    public Car(String model,String color,char horsePower){
        this.model= "Ford Mustang";
        this.color= "Blue";
        this.horsePower= 315;
    }




    public void startCar()
    {
        System.out.println("Vehicle started!");
    }

    public String stopCar(){
        String output = "Vehicle stopped!";
        return output;
    }

}
