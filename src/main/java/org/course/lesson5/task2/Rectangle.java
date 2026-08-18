package org.course.lesson5.task2;

public class Rectangle implements Figure{
    private String name;
    private int a;
    private int b;
    private String fillColor;
    private String borderColor;

    public Rectangle(String name, int a, int b, String fillColor, String borderColor){
        this.name=name;
        this.a=a;
        this.b=b;
        this.fillColor=fillColor;
        this.borderColor=borderColor;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getP() {
        return (a+b)*2;
    }

    @Override
    public double getS() {
        return a*b;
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
