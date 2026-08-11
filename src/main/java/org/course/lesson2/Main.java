package org.course.lesson2;


public class Main {
    public static void main(String[] args) {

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

    public static boolean isLeapYear (int year){
        if(year%4==0){
            return true;
        }else if(year%100==0){
            return false;
        }else if(year%400==0){
            return true;
        }else {
            return false;
        }
    }


    public static void change(){
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==1){
                arr[i]=0;
                System.out.print(arr[i] + " ");
            }else if (arr[i]==0){
                arr[i]=1;
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static void makeFull(){
        int[] arr = new int[100];
        int counter = 1;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = counter;
            counter++;
            System.out.print(arr[i] + " ");
        }
    }

    public static void multiply(){
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<6){
                int j = arr[i] * 2;
                arr[i]=j;
            }
            System.out.print(arr[i] + " ");
        }
    }

    public static void diagonal(int[][] arr){
        for (int i = 0; i < arr.length; i++) {
            arr[i][i] = 1;
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void createArr(int len, int initialValue){
        int[] arr = new int[len];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=initialValue;
            System.out.print(arr[i] + " ");
        }
    }
}



