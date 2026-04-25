package com.seha.marvel.hero;


@FunctionalInterface
public interface MyFunctionalInterface {

    void myOnlyAbstractMethodAllowed();
    //void anotherAbstractMethodAllowed();  //compilation error

}
