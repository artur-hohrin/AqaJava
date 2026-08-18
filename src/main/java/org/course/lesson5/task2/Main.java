package org.course.lesson5.task2;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle("Circle",2.3, "Orange", "Black");
        System.out.println(
                "Фигура " + circle.getName() + ", Периметр= " + circle.getP() +
                        ", Площадь= " + circle.getS() + ", Цвет фона - " + circle.getFillColor() + ", Цвет границ - " + circle.getBorderColor());
    }
}
