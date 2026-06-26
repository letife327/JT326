package org.example.part6;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class Test10 {
    public static void main(String[] args) {
        IntStream.rangeClosed(0,20)
                .filter(number->number>10 && number<15)
                .forEach(System.out::println);
    }
}
