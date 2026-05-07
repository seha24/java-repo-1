package com.seha.lambda;

public class LexicalScope {

    public static void main(String[] args) {


        String input1 = "str1";
        //Printer printer1 = (input1)-> System.out.println(input1); //compilation error
        Printer printer1 = (input2)-> System.out.println(input1);
        printer1.print(input1);


        System.out.println("----------------------------------------");
        Printer printer2 = (input2)-> System.out.println(input1);
        String input2 = "str1";
        printer2.print(input2);


        System.out.println("----------------------------------------");
        String input3 = "str1";
        Printer printer3 = (input4)-> {
            //input3 = "str3"; //compilation error
            System.out.println(input4);
            System.out.println(input3);
        };
        printer3.print(input3);


        System.out.println("----------------------------------------");
        String input4 = "str1";
        //input4 = "str4";

        Printer printer4 = (input5)-> {
            System.out.println(input5);
            System.out.println(input4); //compilation error: input4 is not acting as an implicit final
                                        //Variable used in lambda expression should be final or effectively final
        };
        printer4.print(input4);



        System.out.println("----------------------------------------");
        String input5 = "str1";

        Printer printer5 = (input6)-> {

            String msg1 = "local variable allowed";

            System.out.println(input6);
            System.out.println(input5);
            System.out.println(msg1);
        };
        printer5.print(input5);





    }

}
