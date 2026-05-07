package com.seha.lambda;

public class ThisDemo {

    public static void main(String[] args) {

        ThisDemo thisDemo1 = new ThisDemo();

        thisDemo1.getLambdaPrinter().print("getLambdaPrinter");
        System.out.println("--------------------------");
        thisDemo1.getAnonymousPrinter().print("getAnonymousPrinter");

    }

    public Printer getLambdaPrinter(){
        Printer printer1 = (msg) -> System.out.println(msg + " :\t\t" + this.getClass());
        return printer1;
    }

    public Printer getAnonymousPrinter(){
        Printer printer1 = new Printer() {
            @Override
            public void print(String input) {
                System.out.println(input + " :\t" + this.getClass());
            }
        };

        return printer1;
    }



}
