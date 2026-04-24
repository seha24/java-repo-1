package com.seha.marvel.hero;



public interface SuperHero {


    /*public*/ String userPower();

    /**
     * if Y : received smash the villain
     * if N : arrest the villain
     * @param charVar indicated Y or N
     * @return - returns the status
     */
    String stopVillain(char charVar);


}
