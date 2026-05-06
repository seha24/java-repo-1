package com.seha.lambda;

public class AnonymousClassDemo {

    public static void main(String[] args) {

       Hello hello1 = new Hello() {
           @Override
           public void greeting() {
               System.out.println("Anonymous: hello! ---1---");
           }
       };

       process(hello1);


       process(new Hello() {
            @Override
            public void greeting() {
                System.out.println("Anonymous: hello! ---2---");
            }
        });


        process(new Hello() {
            private String string1;

            @Override
            public void greeting() {
                System.out.println("Anonymous: "+ (this.string1 = "hello") +"! ---3---");
            }
        });


    }


    public static void process(Hello h){
        h.greeting();
    }


}
