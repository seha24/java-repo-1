public class Car {

    String model;
    String color;
    char horsePower;

    static final byte NUM_OF_WHEELS = 4;


    {
        System.out.println("Instance Initialization Block - creating a Car object...");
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
