package com.seha.marvel.heros;

//import com.seha.marvel.base.Person;

public class IronMan extends com.seha.marvel.base.Person {

    public void usePower(){
        System.out.println("iron man is now using his power!");
    }

    @Override
    public void walk() {
        //super.walk();
        System.out.println("iron man is using his suit to walk!");
    }

    @Override
    public void eat(String food){
        super.eat("rice");
        //super.eat(food);
        System.out.println("ironman is eating " + food);
    }

    //------------ Overloading methods ------------
    public void eat(){
        System.out.println("method overloading (1)");
    }

    public void eat(String food, int quantity){
        System.out.println("method overloading (2)");
    }

    public void eat(int quantity, String food){
        System.out.println("method overloading (3)");
    }




    //----------------------------------------------
    private void callOverriddenEatMethod(){
      super.eat("rice");
//    eat("rice");
    }

    public void publicCallOverriddenEatMethod(){
        callOverriddenEatMethod();
    }

}
