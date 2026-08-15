package org.course.lesson4.task2;

public class Triangle implements Figure{
    private String name;
    private int a;
    private int b;
    private int c;
    private String fillColor;
    private String borderColor;

    public Triangle(String name, int a, int b, int c, String fillColor, String borderColor){
        this.name=name;
        this.a=a;
        this.b=b;
        this.c=c;
        this.fillColor=fillColor;
        this.borderColor=borderColor;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getP() {
        return a+b+c;
    }

    @Override
    public double getS() {
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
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
