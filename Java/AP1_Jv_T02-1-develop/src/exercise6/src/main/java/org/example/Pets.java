package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Pets {
    private List<Animal> animals;
    private Scanner scanner;
    private AnimalIterator iterator;

    public Pets() {
        this.animals = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.iterator = new AnimalIterator(animals); // Создаем итератор для списка
    }

    public void addPet(String type, String name, int age) {
        try {
            if (age <= 0) {
                throw new IllegalArgumentException("Incorrect input. Age <= 0");
            }

            Animal pet;
            if (type.equalsIgnoreCase("dog")) {
                pet = new Dog(name, age);
            } else {
                pet = new Cat(name, age);
            }

            animals.add(pet);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }
    }

    public void displayPets() {
        iterator.reset(); // Сбрасываем итератор перед использованием

        while (iterator.hasNext()) {
            System.out.println(iterator.next().toString());
        }
    }

    public void run() {
        try {
            int count = Integer.parseInt(scanner.nextLine());

            for (int i = 0; i < count; i++) {
                String type = "";

                try {
                    type = scanner.nextLine();
                    if (!type.equalsIgnoreCase("dog") && !type.equalsIgnoreCase("cat")) {
                        System.out.println("Incorrect input. Unsupported pet type");
                        continue;
                    }
                    String name = scanner.nextLine();

                    try {
                        int age = Integer.parseInt(scanner.nextLine());

                        addPet(type, name, age);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age format. Please enter a valid number.");
                        scanner.nextLine(); // Очищаем буфер ввода
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format. Please enter a valid number.");
                    scanner.nextLine(); // Очищаем буфер ввода
                    continue;
                }
            }

            displayPets();
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter a valid number.");
        } finally {
            scanner.close();
        }
    }

    public static void main(String[] args) {
        Pets pet = new Pets();
        pet.run();
    }
}