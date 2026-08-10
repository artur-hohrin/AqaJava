package org.course.lesson2;

public class Main {
    public static void main(String[] args) {
        System.out.println(summary(11, 2));
        checkNumber(-15);
        numberChecker(1);
        print("ку", 7);
    }

    public static boolean summary(int a, int b) {
        int calc = a + b;

        if (calc >= 10 && calc <= 20) {
            return true;
        } else {
            return false;
        }
    }

    public static void checkNumber (int a){
        if (a>=0) {
            System.out.println(a + " - положительное число");
        }else {
            System.out.println(a + " - отрицательное число");
        }
    }

    public static boolean numberChecker (int a){
        if (a>=0){
            return false;
        }else {
            return true;
        }
    }

    public static void print (String str, int a){
        for (int i = 0; i < a; i++) {
            System.out.println(str);
        }
    }
}



