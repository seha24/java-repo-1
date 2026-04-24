package com.seha.marvel.hero;



public interface SuperHero extends Person{


    /*public*/ String userPower();

    /**
     * if y : received smash the villain
     * if n : arrest the villain
     * @param charVar indicated y or n
     * @return - returns the status
     */
    String stopVillain(char charVar);


}
