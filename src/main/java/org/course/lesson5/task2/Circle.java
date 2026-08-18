package org.course.lesson5.task2;

public class Circle implements Figure{
    private String name;
    private double radius;
    private String fillColor;
    private String borderColor;

    public Circle(String name, double radius, String fillColor, String borderColor){
        this.name=name;
        this.radius=radius;
        this.fillColor=fillColor;
        this.borderColor=borderColor;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getP() {
        return 2*Math.PI*radius;
    }

    @Override
    public double getS() {
        return Math.PI * radius * radius;
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }
}
