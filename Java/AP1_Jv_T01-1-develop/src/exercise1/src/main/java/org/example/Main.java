package org.example;
import java.util.Locale;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static double distance(double x1, double y1, double x2, double y2){
        return Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
    }

    public static boolean IsValidTriangle(double x1, double y1, double x2, double y2, double x3, double y3){
        double ab = distance(x1,y1,x2,y2);
        double bc = distance(x2,y2,x3,y3);
        double ca = distance(x3,y3,x1,y1);

        return (ab + bc > ca) && (bc +ca > ab) && (ca + ab > bc);
    }

    public static double PerimeterTriangle(double x1, double y1, double x2, double y2, double x3, double y3){
        return distance(x1,y1,x2,y2) + distance(x2,y2,x3,y3) + distance(x3,y3,x1,y1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.getDefault());;
        boolean continueInput = true;
        while (continueInput){
            try{
                System.out.println("Введите вершины трех сторон");
                double x1 = scanner.nextDouble();
                double y1 = scanner.nextDouble();
                double x2 = scanner.nextDouble();
                double y2 = scanner.nextDouble();
                double x3 = scanner.nextDouble();
                double y3 = scanner.nextDouble();

                if (!IsValidTriangle(x1,y1,x2,y2,x3,y3)){
                    System.out.println("it isn't triangle");
                    break;
                }

                double perimeter = PerimeterTriangle(x1,y1,x2,y2,x3,y3);
                System.out.printf("Perimeter: %.3f%n" ,perimeter);

                continueInput = false;
            } catch(InputMismatchException e){ //конструкция для обработок ошибок ввода
                System.out.println("Couldn't parse a number. Please, try again");
                scanner.next();//пропускаем ввод
                scanner.nextLine(); // Очищаем буфер ввода
            }
        }

        scanner.close();

    }
}