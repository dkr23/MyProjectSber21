package org.example;

public class Dog extends Animal {
    public Dog(String name, int age, double weight, double feed) {
        super(name, age, weight, feed);
    }

    public double getFeedInfoKg() {
        return feed = weight * 0.3;
    }

    @Override
    public String toString() {
        return String.format("Dog name = %s, age = %d, mass = %.2f, feed = %.2f", getName(), getAge(), getWeight(), getFeedInfoKg());
    }
}