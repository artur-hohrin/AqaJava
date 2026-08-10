package org.course.lesson1;

    public class Main {
        public static void main(String[] args) {
            Main main = new Main();

            main.printThreeWords();
            main.checkSumSign();
            main.printColor();
            main.compareNumbers();


        }

        public void printThreeWords(){
            System.out.println("Orange");
            System.out.println("Banana");
            System.out.println("Apple");
        }

        public void checkSumSign(){
            int a = 11;
            int b = 5;

            int sum = a+b;

            if (sum>=0){
                System.out.println("Сумма положительная");
            }else {
                System.out.println("Сумма отрицательная");
            }
        }

        public void printColor(){
            int value = 33;

             if (value<=0){
                 System.out.println("Красный");
             } else if (value>0&&value<=100) {
                 System.out.println("Желтый");
             }else {
                 System.out.println("Зеленый");
             }
        }

        public void compareNumbers(){
            int a = 11;
            int b = 334;

            if (a>=b){
                System.out.println("a >= b");
            }else {
                System.out.println("a < b");
            }
        }
}
