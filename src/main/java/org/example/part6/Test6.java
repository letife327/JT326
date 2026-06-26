package org.example.part6;

import java.util.ArrayList;
import java.util.List;

public class Test6 {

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
        list.add("");

        list.stream().forEach(System.out::println);
        System.out.println();
        list.stream().filter(l-> !l.trim().isEmpty()).forEach(System.out::println);
    }

}
