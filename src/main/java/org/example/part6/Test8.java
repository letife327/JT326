package org.example.part6;

import java.util.ArrayList;
import java.util.List;

public class Test8 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(6);
        list.add(1);
        list.add(44);
        list.add(67);
        list.add(9);
        list.add(12);
        list.add(15);
        list.add(45);

       long count =  list.stream().filter(l->l%2==0).count();
        System.out.println(count);
    }
}
