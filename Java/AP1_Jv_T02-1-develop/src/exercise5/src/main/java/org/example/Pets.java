    package org.example;

    import java.util.ArrayList;
    import java.util.List;
    import java.util.Scanner;
    import java.util.Comparator;
    import java.util.concurrent.CompletableFuture;
    import java.util.concurrent.ExecutionException;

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

                Animal pet;
                if (type.equalsIgnoreCase("dog")) {
                    pet = new Dog(name, age);
                } else {
                    pet = new Cat(name, age);
                }

                pets.add(pet);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                return;
            }
        }

        public void displayPets() {
            pets.sort(Comparator.comparingDouble(Animal::getEndTime));
            for (Animal pet : pets) {
                System.out.println(pet.toString());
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
                            scanner.nextLine();
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Please enter a valid number.");
                        scanner.nextLine();
                        continue;
                    }
                }

                // Запускаем прогулки асинхронно
                List<CompletableFuture<Void>> futures = new ArrayList<>();
                long startTime = System.currentTimeMillis();

                for (Animal pet : pets) {
                    CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                        try {
                            long currentTime = System.currentTimeMillis();
                            pet.setStartTime((currentTime - startTime) / 1000.0);

                            double walkTime = pet.goToWalk();

                            currentTime = System.currentTimeMillis();
                            pet.setEndTime((currentTime - startTime) / 1000.0);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            System.err.println("Прогулка питомца была прервана: " + pet.getName());
                        }
                    });
                    futures.add(future);
                }

                // Ждём завершения всех прогулок
                CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get();

                displayPets();
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a valid number.");
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Ошибка при ожидании завершения прогулок: " + e.getMessage());
            } finally {
                scanner.close();
            }
        }

        public static void main(String[] args) {
            Pets pet = new Pets();
            pet.run();
        }
    }