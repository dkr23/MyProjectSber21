package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Pets {
    private List<Animal> pets;
    private Scanner scanner;

    public Pets() {
        this.pets = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void addPet(String type, String name, int age) {
        try {
            if (age <= 0) {
                throw new IllegalArgumentException("Incorrect input. Age <= 0");
            }

            Animal pet = null;
            if (type.equalsIgnoreCase("dog")) {
                pet = new Dog(name, age);
            } else if(type.equalsIgnoreCase("cat")) {
                pet = new Cat(name, age);
            }else if(type.equalsIgnoreCase("hamster")) {
                pet = new Hamster(name, age);
            }else if(type.equalsIgnoreCase("guinea")) {
                pet = new GuineaPig(name, age);
            }

            if (pet != null) {
                pets.add(pet);
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return; // Прерываем выполнение метода при любой ошибке
        }
    }

    public void displayPets() {
        for (Animal pet : pets) {
            if (pet instanceof Herbivore) {
                System.out.println(pet.toString());
            }
        }

        for (Animal pet : pets) {
            if (pet instanceof Omnivore) {
                System.out.println(pet.toString());
            }
        }

    }

    public void run() {
        try {
            int count = Integer.parseInt(scanner.nextLine());

            for (int i = 0; i < count; i++) {
                String type = "";

                try {
                    type = scanner.nextLine();
                    if (!type.equalsIgnoreCase("dog") && !type.equalsIgnoreCase("cat") && !type.equalsIgnoreCase("hamster") && !type.equalsIgnoreCase("guinea")) {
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