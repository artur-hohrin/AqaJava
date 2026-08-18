package org.course.lesson5.task1;

public class Cat extends Animal {
    private String name;
    private static int catCount = 0;
    private final int RUN_LIMIT = 200;
    private final int SWIM_LIMIT = 0;

    public Cat (String name){
        this.name = name;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    @Override
    public void run(int runDistance) {
        if (runDistance>RUN_LIMIT){
            System.out.println("Кот " + name + "не может столько пробежать");
        }else {
        System.out.println("Кот " + name + "пробежал " + runDistance + " м.");
    }
    }

    @Override
    public void swim(int swimDistance) {
        if (swimDistance>=SWIM_LIMIT){
        System.out.println("Кот " + name + " не умеет плавать");
    }
    }
}
