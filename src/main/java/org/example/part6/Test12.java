package org.example.part6;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Test12 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        Optional<Integer> minElement = numbers.stream().min((n1, n2)->{
            if(n1<n2){
                return -1;
            }
            else if (n1>n2){
                return 1;
            }
            return 0;
        });

        System.out.println(minElement.orElse(null));
    }
}
