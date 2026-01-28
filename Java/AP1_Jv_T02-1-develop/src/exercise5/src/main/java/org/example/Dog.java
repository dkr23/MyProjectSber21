package org.example;
import java.util.concurrent.TimeUnit;

public class Dog extends Animal {
    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public double goToWalk() throws InterruptedException {
        double walkTime = getAge() * 0.5;
        TimeUnit.SECONDS.sleep((long)walkTime);
        return walkTime;
    }

    @Override
    public String toString() {
        return String.format("Dog name = %s, age = %d, start time = %.2f, end time = %.2f",
                getName(), getAge(), getStartTime(), getEndTime());
    }
}