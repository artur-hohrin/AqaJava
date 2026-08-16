package org.course.lesson7.task1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        ArrayList <String> arrayList = new ArrayList<>();
        arrayList.add("яблоко");
        arrayList.add("банан");
        arrayList.add("яблоко");
        arrayList.add("груша");
        arrayList.add("банан");
        arrayList.add("яблоко");
        arrayList.add("арбуз");
        arrayList.add("арбуз");
        arrayList.add("апельсин");
        arrayList.add("груша");
        arrayList.add("банан");
        arrayList.add("дыня");

        Map<String, Integer> map = new HashMap<>();
        for(String fruits : arrayList){
            if(map.containsKey(fruits)){
                int count = map.get(fruits);
                map.put(fruits, count + 1);
            }else {
                map.put(fruits, 1);
            }
        }

        for(Map.Entry<String, Integer> result : map.entrySet()){
            System.out.println(result.getKey() + " " + result.getValue());
        }

    }
}
