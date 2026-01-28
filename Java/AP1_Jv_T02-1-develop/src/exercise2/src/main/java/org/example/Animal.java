package org.example;

public abstract class Animal {
    protected String name;
    protected int age;
    protected double weight;
    protected double feed;

    public Animal(String name, int age, double weight, double feed) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.feed = feed;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getWeight() {
        return weight;
    }


    @Override
    public String toString() {
        return String.format("Animal name = %s, age = %d, mass = %f, feed = %f", name, age, weight, feed);
    }
}