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

        public void addPet(String type, String name, int age, double weight, double feed) {
            try {
                if (age <= 0) {
                    throw new IllegalArgumentException("Incorrect input. Age <= 0");
                }

                Animal pet;
                if (type.equalsIgnoreCase("dog")) {
                    pet = new Dog(name, age, weight, weight * 0.3);
                } else {
                    pet = new Cat(name, age, weight, weight * 0.1);
                }

                pets.add(pet);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        public void displayPets() {
            for (Animal pet : pets) {
                System.out.println(pet.toString());
            }
        }

        public void run() {
            try {
                int count = Integer.parseInt(scanner.nextLine());

                for (int i = 0; i < count; i++) {
                    String type = scanner.nextLine();

                    // Сначала проверяем тип питомца
                    if (!type.equalsIgnoreCase("dog") && !type.equalsIgnoreCase("cat")) {
                        System.out.println("Incorrect input. Unsupported pet type");
                        continue;
                    }

                    String name = scanner.nextLine();

                    // Сначала читаем строку с возрастом
                    String ageStr = scanner.nextLine();
                    int age;

                    // Проверяем возраст до преобразования в число
                    if (ageStr.startsWith("-")) {
                        System.out.println("Incorrect input. Age <= 0");
                        continue;
                    }

                    try {
                        age = Integer.parseInt(ageStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid age format. Please enter a valid number.");
                        continue;
                    }

                    // Сначала читаем строку с весом
                    String weightStr = scanner.nextLine();

                    // Проверяем вес до преобразования в число
                    if (weightStr.startsWith("-")) {
                        System.out.println("Incorrect input. Mass <= 0");
                        continue;
                    }

                    double weight;
                    try {
                        weight = Double.parseDouble(weightStr.replace(',', '.'));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Please enter a valid number.");
                        continue;
                    }

                    double feed = weight * (type.equalsIgnoreCase("dog") ? 0.3 : 0.1);
                    addPet(type, name, age, weight, feed);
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
