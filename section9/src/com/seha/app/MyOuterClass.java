package com.seha.app;

public class MyOuterClass {

    public static void main(String[] args) {
        showMyOuterClass();
    }

    public static void showMyOuterClass(){
        MyInnerClass.showMyInnerClass();
    }

    //private static class MyInnerClass{
    //public static class MyInnerClass{
    static class MyInnerClass{

        //private void display(){
        public void display(){
            System.out.println("message from MyInnerClass!");
        }

        private static void showMyInnerClass(){
            System.out.println("message is showed!");
        }

    }


}
