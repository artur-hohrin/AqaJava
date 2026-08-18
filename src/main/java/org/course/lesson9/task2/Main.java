package org.course.lesson9.task2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> arr = new ArrayList<>(Arrays.asList("f10", "f15", "f2", "f4", "f4"));
        arr.stream().sorted().collect(Collectors.toList());
        System.out.println(arr);
    }
}
