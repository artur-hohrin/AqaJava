package org.course.lesson7;

public class Main {
    public static void main(String[] args) {

        String[][] correctArray = {
                {"1", "1", "1", "1"},
                {"1", "1", "1", "1"},
                {"1", "1", "1", "1"},
                {"1", "1", "1", "1"}
        };

        String[][] wrongSizeArray = {
                {"1", "1", "1", "1"},
                {"1", "1", "1", "1"},
                {"1", "1", "1", "1"}
        };

        String[][] wrongDataArray = {
                {"1", "1", "1", "1"},
                {"1", "1", "буква", "1"},
                {"1", "", "1", "1"},
                {"1", "1", "1", "1"}
        };

        try {
            int result = ArrayCalc.processArray(correctArray);
            System.out.println(result);

             int result2 = ArrayCalc.processArray(wrongSizeArray);
            System.out.println(result2);

            int result3 = ArrayCalc.processArray(wrongDataArray);
            System.out.println(result3);

        } catch (MyArraySizeException e) {
            System.out.println("Перехвачено исключение размера: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Перехвачено исключение данных: " + e.getMessage());
        }
    }
}

