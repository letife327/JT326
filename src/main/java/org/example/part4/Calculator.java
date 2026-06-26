package org.example.part4;

public class Calculator {

    public int divide(int a,int b){
        if(b==0){
            throw new BaseException("Can not divide by zero");
        }
        return a/b;
    }
}
