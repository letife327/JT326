package org.example.part3;

import java.util.Arrays;
import java.util.HashMap;

public class Test1 {

    public static void main(String[] args) {


        int[] arr = {2,5,7,8};
        int target= 9;
        System.out.println(Arrays.toString(findSum(arr,target)));

    }

    private static int[] findSum(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(i,arr[i]);
        }
        for(int i=0;i<map.size();i++){
            for(int j =i+1;j<map.size();j++){
                if (map.get(i)+map.get(j)==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
}
