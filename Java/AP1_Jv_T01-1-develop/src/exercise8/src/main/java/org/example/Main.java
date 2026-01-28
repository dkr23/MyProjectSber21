package org.example;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isFirstNumber = true;
        int count = 0;
        int PreviousNumber = 0;
        while (true) {
            try {
                int number = scanner.nextInt();
                count++;

                if (!isFirstNumber && number < PreviousNumber){
                    System.out.println("The sequence is not ordered from the ordinal number of the number \" " + count);
                    break;
                }

                PreviousNumber = number;
                isFirstNumber = false;
            } catch (InputMismatchException e) {
                if (count > 0){
                    System.out.println("The sequence is ordered in ascending order");
                }else {
                    System.out.println("Input error");
                }
                break;
            }
        }
        scanner.close();
    }
}