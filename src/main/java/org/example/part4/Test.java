package org.example.part4;

public class Test {

    public static void main(String[] args) {
        int a=12;
        int b=0;
        Calculator calculator = new Calculator();
        try{
            int result   = calculator.divide(a,b);
            System.out.println(result);
            }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Proqram dayandi");
    }
}
