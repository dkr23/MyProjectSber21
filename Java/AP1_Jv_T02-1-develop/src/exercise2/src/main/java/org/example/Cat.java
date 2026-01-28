package org.example;

public class Cat extends Animal {
    public Cat(String name, int age, double weight, double feed) {
        super(name, age, weight, feed);
    }

    public double getFeedInfoKg() {
        return feed = weight * 0.1;
    }

    @Override
    public String toString() {
        return String.format("Cat name = %s, age = %d, mass = %.2f, feed = %.2f", getName(), getAge(), getWeight(), getFeedInfoKg());
    }
}
