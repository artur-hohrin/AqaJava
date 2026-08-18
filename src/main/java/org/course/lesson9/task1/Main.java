package org.course.lesson9.task1;

import java.util.Arrays;

public class Main {
    static int num[] = {1,2,34,54,1,24,34,23};
    static long even = Arrays.stream(num).filter(n ->n%2==0).count();

    public static void main(String[] args) {
        System.out.println(even);
    }
}
