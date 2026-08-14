package org.course.lesson4.task1;

public class Dog extends Animal {
    private String name;
    private static int dogCount = 0;
    private final int RUN_LIMIT = 500;
    private final int SWIM_LIMIT = 10;

    public Dog(String name){
        this.name = name;
        dogCount++;
    }
    public int getDogCount(){
        return dogCount;
    }

    @Override
    public void run(int runDistance) {
        if (runDistance>RUN_LIMIT){
            System.out.println("Собака " + name + " не может столько пробежать");
        }else {
            System.out.println("Собака " + name + " побежала " + runDistance + " м.");
        }
    }

    @Override
    public void swim(int swimDistance) {
        if (swimDistance>SWIM_LIMIT){
            System.out.println("Собака " + name + " не может столько проплыть");
        }else {
            System.out.println("Собака " + name + " проплыла " + swimDistance + " м.");
        }
    }
}
