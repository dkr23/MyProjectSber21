package org.example;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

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

                for (int m = 0; m < size; m++){
                    int k = scanner.nextInt();
                    numbers[m] = k;
                }

                int count = 0;
                int sum = 0;
                for (int m = 0; m < size; m++){
                    if (numbers[m] < 0){
                        sum+= numbers[m];
                        count++;
                    }
                }
                if (sum == 0){
                    System.out.printf("There are no negative elements");
                }   else {
                    int AVGArithmeticNegative = sum / count;
                    System.out.printf("%d%n", AVGArithmeticNegative);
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