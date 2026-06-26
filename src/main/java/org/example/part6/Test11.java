package org.example.part6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Test11 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        List<Integer> newList = numbers.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(newList);
    }
}
