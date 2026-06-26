package org.example.part3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Test4 {

    public static void main(String[] args) {
        System.out.println(findMoreRepeatedElement("SSalllammm"));
    }

    private static List<Character> findMoreRepeatedElement(String s1) {
        HashMap<Character, Integer> map = new HashMap<>();
        //Salam
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }
        int max=0;

        for (char key: map.keySet()){
            if (map.get(key)>max){
               max = map.get(key);
            }
        }

        List<Character> list = new ArrayList<>();
        for(char key: map.keySet()){
            if (map.get(key)==max){
                list.add(key);
            }
        }

        return list;
    }


}
