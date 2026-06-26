package org.example.part3;

import java.io.CharArrayReader;
import java.util.HashMap;

public class Test2 {

    public static void main(String[] args) {
        //alma - mala (true)  , alma - malak (false)
        String s1 ="alma";
        String s2 = "mala";
        System.out.println(isAnagramV2(s1,s2));
    }

    private static boolean isAnagram(String s1, String s2) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (map1.containsKey(c)) {
                map1.put(c, map1.get(c) + 1);
            } else {
                map1.put(c, 1);
            }
        }

        for (int i = 0; i < s2.length(); i++) {
            char c = s2.charAt(i);
            if (map2.containsKey(c)) {
                map2.put(c, map2.get(c) + 1);
            } else {
                map2.put(c, 1);
            }
        }

       return map1.equals(map2);
    }

    private static boolean isAnagramV2(String s1,String s2){
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        for (int i=0 ;i<s2.length();i++){
            char c = s2.charAt(i);
            if (!map.containsKey(c)) return false;
            map.put(c, map.get(c)-1);
            if (map.get(c)==0){
                map.remove(c);
            }
        }
        return map.isEmpty();
    }
}
