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
        
    }

}
