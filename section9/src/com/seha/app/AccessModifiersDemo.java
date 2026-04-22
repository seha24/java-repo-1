package com.seha.app;

 public class AccessModifiersDemo {

    private int privateVar1;
    protected int protectedVar1;
    public int publicVar1;
    int defaultVar1;

    public void publicMethod() {System.out.println("message from: publicMethod");}
    private void privateMethod() {System.out.println("message from: privateMethod");}
    protected void protectedMethod() {System.out.println("message from: protectedMethod");}
    void defaultMethod() {System.out.println("message from: defaultMethod");}


}
