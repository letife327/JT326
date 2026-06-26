package org.example.part6;

import java.util.ArrayList;
import java.util.List;

public class Test5 {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Ali");
        list.add("Rza");
        list.add("Davud");
        list.add("Nihad");
        list.add("Nurlana");
        list.add("Saleh");
        list.add("Ilkin");
        list.add("Fidan");


        list.stream().sorted().forEach(System.out::println);
    }

}
