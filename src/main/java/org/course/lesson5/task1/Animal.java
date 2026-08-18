package org.course.lesson5.task1;

public class Animal {
    private int animalCount = 0;

    public Animal(){
        animalCount++;
    }
    public int getAnimalCount(){
        return animalCount;
    }

    public void run(int runDistance){
        System.out.println("Животное пробежало " + runDistance + " м.");
    }

    public void swim(int swimDistance){
        System.out.println("Животное проплыло " + swimDistance + " м.");
    }
}
