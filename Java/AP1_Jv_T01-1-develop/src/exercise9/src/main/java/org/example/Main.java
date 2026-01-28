package org.example;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

    public class Main {

            public static List<String> filterStrings(List<String> sourceList, String substring) {
                List<String> result = new ArrayList<>();

                for (String str : sourceList) {
                    if (str.contains(substring)) {
                        result.add(str);
                    }
                }

                return result;
            }

            public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                int n = scanner.nextInt();
                scanner.nextLine();

                // Создаем список и читаем строки
                List<String> strings = new ArrayList<>(n);
                for (int i = 0; i < n; i++) {
                    strings.add(scanner.nextLine());
                }

                // Читаем подстроку для фильтрации
                String substring = scanner.nextLine();

                // Фильтруем строки
                List<String> filtered = filterStrings(strings, substring);

                for (int i = 0; i < filtered.size(); i++){
                    System.out.printf("%s", filtered.get(i));
                    if (i < filtered.size() - 1){
                        System.out.printf(",");
                    }
                }

                scanner.close();
            }
        }
