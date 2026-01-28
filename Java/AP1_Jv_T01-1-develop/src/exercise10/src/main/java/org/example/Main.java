package org.example;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<User> users = new ArrayList<>();

        int count = Integer.parseInt(scanner.nextLine());

        int validUserCount = 0;

        while (validUserCount < count) {
            String name = scanner.nextLine();
            int age;

            boolean validInput = false;


            while (!validInput) {
                try {
                    age = Integer.parseInt(scanner.nextLine());


                    if (age <= 0) {
                        System.out.println("Incorrect input. Age <= 0");
                        break;
                    }


                    users.add(new User(name, age));
                    validInput = true;
                    validUserCount++;

                } catch (NumberFormatException e) {

                    System.out.println("Couldn't parse a number. Please, try again");
                    break;
                }
            }
        }

        //Java Stream API
        String adultNames = users.stream()
                .filter(user -> user.getAge() >= 18)
                .map(User::getName)
                .reduce((a, b) -> a + ", " + b)
                .orElse("");


        System.out.println(adultNames);

        scanner.close();
    }
}
//java -cp java org.example.Main