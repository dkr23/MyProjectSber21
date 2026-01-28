package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void readFile(String filename, int MaxCount) {
        // Создаем полный путь к файлу
        String fullPath = filename;

        try (BufferedReader reader = new BufferedReader(new FileReader(fullPath))) {
            double[] array = new double[MaxCount];
            int count = 0;

            String line;
            while ((line = reader.readLine()) != null) {
                String[] numbers = line.split("\\s+");

                for (String numStr : numbers) {
                    try {
                        double number = Double.parseDouble(numStr);
                        if (count >= MaxCount) break;

                        array[count] = number;
                        System.out.printf("%.1f ", array[count]);
                        count++;
                    } catch (NumberFormatException e) {
                        continue;
                    }
                }

                if (count >= MaxCount) break;
            }

            if (count < MaxCount) {
                System.out.println("\nInput error. Insufficient number of elements");
                return;
            }

            System.out.println("\nCount: " + count);

            for (int i = 0; i < count; i++) {
                System.out.printf("%.1f ", array[i]);
            }

            double min = array[0];
            double max = array[0];
            for (int i = 0; i < count; i++) {
                if (array[i] < min) min = array[i];
                if (array[i] > max) max = array[i];
            }

            try (FileWriter writer = new FileWriter("result.txt")) {
                writer.write(String.format("%.1f %.1f", min, max));
                System.out.println("\nSaving min and max values in file");
            } catch (IOException e) {
                System.out.println("Error writing to result.txt");
            }
        } catch (IOException e) {
            System.out.println("Input error. File isn't exist");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Enter filename:");
                String filename = scanner.next();
                System.out.println("Enter size:");
                int size = scanner.nextInt();

                if (size <= 0) {
                    System.out.println("Input error. Size <= 0");
                    continue;
                }

                readFile(filename, size);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Couldn't parse a number. Please, try again");
                scanner.next();
            }
        }
        scanner.close();
    }
}