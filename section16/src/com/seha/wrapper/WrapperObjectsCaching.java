package com.seha.wrapper;

public class WrapperObjectsCaching {


    public static void main(String[] args) {

        Integer obj1 = 20;
        Integer obj2 = 20;

        System.out.println("obj1 == obj2:\t" + (obj1 == obj2));

        Integer obj3 = 120;
        Integer obj4 = 120;

        System.out.println("obj3 == obj4:\t" + (obj3 == obj4));

        Integer obj5 = 300;
        Integer obj6 = 300;

        System.out.println("obj5 == obj6:\t" + ((obj5 == obj6)));

        Integer obj7 = new Integer(120);
        Integer obj8 = new Integer(120);

        System.out.println("obj7 == obj8:\t" + (obj7 == obj8));

        Integer obj9 = Integer.valueOf(120);
        Integer obj10 = Integer.valueOf(120);

        System.out.println("obj9 == obj10:\t" + (obj9 == obj10));

        Integer obj11 = Integer.valueOf(300);
        Integer obj12 = Integer.valueOf(300);

        System.out.println("obj9 == obj10:\t" + (obj11 == obj12));

    }

}
