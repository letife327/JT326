package org.example;

import org.example.part5.Box;
import org.example.part5.Student;

public class Main {
    public static void main(String[] args) throws Exception {
        Box<Student> object1  =new Box<>();
        Box box = new Box();
        object1=box;
        String a = "1";
        String b="2";
        a=b;
    }


}