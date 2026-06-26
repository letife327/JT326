package org.example.part3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Test5 {
    public static void main(String[] args) {
        String s = "abcabcd";
        System.out.println(findLongWord(s));
    }

    private static String findLongWord(String s) {
        StringBuilder result = new StringBuilder();
        Map<Character, Integer> map = new HashMap<>();
        List<String> list = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                result = new StringBuilder();
                map.clear();
                map.put(s.charAt(i), 1);
                result.append(s.charAt(i));
            } else {
                map.put(s.charAt(i), 1);
                result.append(s.charAt(i));
                list.add(String.valueOf(result));
            }
        }

        int max = 0;
        String longWord = "";
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).length() > max) {
                max = list.get(i).length();
                longWord = list.get(i);
            }
        }
        return longWord;
    }

}
