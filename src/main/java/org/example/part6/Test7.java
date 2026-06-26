package org.example.part6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Test7 {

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

        Optional<String> longestName = list.stream().max((s1, s2)->{
          if (s1.length()>s2.length()){
              return 1;
          }
          if (s1.length()<s2.length()){
              return -1;
          }
          return 0;
      });

        System.out.println(longestName.orElse(""));
    }

}
