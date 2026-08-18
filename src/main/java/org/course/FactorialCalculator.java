package org.course;

public class FactorialCalculator {

    public static long calculate (int num){
        int factorial = 1;

        if (num < 0) {
            throw new IllegalArgumentException("Число не должно быть отрицательным");
        }

        for (int i = 1; i <= num ; i++) {
            factorial = factorial*i;
        }return factorial;
    }
}

