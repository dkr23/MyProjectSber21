package org.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {


    private static boolean FirstLastDigit(int number) {
        if (number == 0) {
            return true;
        }

        int lastDigit = number % 10;
        int firstDigit = number;

        while (firstDigit >= 10) {
            firstDigit /= 10;
        }

        return firstDigit == lastDigit;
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

                int[] numbers = new int[size];
                int[] mas = new int[size];
                int count = 0;

                // Заполняем исходный массив
                for (int m = 0; m < size; m++) {
                    int k = scanner.nextInt();
                    numbers[m] = k;
                }

                // Находим числа с совпадающими цифрами
                for (int m = 0; m < size; m++) {
                    if (FirstLastDigit(numbers[m])) {
                        mas[count] = numbers[m];
                        count++;
                    }
                }

                // Выводим результат
                if (count == 0) {
                    System.out.printf("There are no such elements");
                } else {
                    for (int i = 0; i < count; i++) {
                        System.out.printf("%d ", mas[i]);
                    }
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