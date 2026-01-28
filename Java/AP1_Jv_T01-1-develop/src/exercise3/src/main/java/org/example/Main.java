package org.example;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                int n = scanner.nextInt();

                if (n < 0) {
                    System.out.println("Couldn't parse a number. Please, try again");
                    continue;
                }

                if (n > 46) {
                    System.out.println("Too large n");
                    break;
                }
                long result = fibonacci(n);

                System.out.printf("%d%n", result);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Couldn't parse a number. Please, try again");
                scanner.next(); // Пропускаем некорректный ввод
            }
        }
        scanner.close();
    }
}