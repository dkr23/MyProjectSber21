package org.example;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static int inputSeconds() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Введите количество секунд: ");
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Couldn't parse a number. Please, try again");
                scanner.next(); // Пропускаем некорректный ввод
            }
        }
    }

    public static int[] ConvertTime(int seconds){
        if (seconds < 0){
            return new int[] {-1, 0, 0};
        }
        int hours = seconds / 3600;
        int remaining = seconds % 3600;
        int minutes = remaining / 60;
        int secs = remaining % 60;

        return new int[] {hours, minutes, secs};
    }

    public static void printTime(int[] time){
        if (time[0] == -1){
            System.out.println("Incorrect time");
            return;
        }

        System.out.printf("%02d:%02d:%02d%n",time[0],time[1],time[2]);
    }

    public static void main(String[] args) {
        int seconds = inputSeconds() ;
        int[] time = ConvertTime(seconds);
        printTime(time);
    }
}