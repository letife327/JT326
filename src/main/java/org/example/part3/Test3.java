package org.example.part3;

import java.util.HashMap;

public class Test3 {

    public static void main(String[] args) {
        System.out.println(findFirstNonrepeatedElement("SSallamm"));
    }

    private static char findFirstNonrepeatedElement(String s1) {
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

        for (char key: map.keySet()){
            if (map.get(key)==1){
                return key;
            }
        }
        return ' ';
    }

}
