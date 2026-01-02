package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String s1 = "test";
        String s2 = s1;
        String s3 = new String("test");

        System.out.println("My number "+ Integer.toString( 500000));
        System.out.println(s1==s2);
        System.out.println(String.format("testing %b", s1==s2));
        System.out.println("equal method " + s1.equals(s2));

        System.out.println("checking s1==s3 "+String.format("testing %b", s1==s3));
        System.out.println("equal method s1.equals(s3) " + s1.equals(s3));

        System.out.println(s1.length());
        Double n1= 940.00;
        Double n2= 882.00;
        System.out.println(n1+n2);
        System.out.println(n1*n2);
        System.out.println(String.format("%.2f",n1/n2));
    }
}