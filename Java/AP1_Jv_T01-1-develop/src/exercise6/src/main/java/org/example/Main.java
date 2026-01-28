package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void selectionSort(double[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;

            // Находим минимальный элемент в неотсортированной части
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Меняем найденный минимальный элемент с текущим
            if (minIndex != i) {
                double temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                int size = scanner.nextInt();

                if (size <= 0) {
                    System.out.println("Input error. Size <= 0");
                    break;
                }

                double[] array = new double[size];

                // Заполняем исходный массив
                for (int m = 0; m < size; m++) {
                    double k = scanner.nextDouble();
                    array[m] = k;
                }

                selectionSort(array);

                for (int i = 0; i < size; i++){
                    System.out.printf("%.1f ",array[i]);
                }

                break;

            } catch (InputMismatchException e) {
                System.out.println("Couldn't parse a number. Please, try again");
                scanner.next(); // Пропускаем некорректный ввод
            }
        }
        scanner.close();
    }

}