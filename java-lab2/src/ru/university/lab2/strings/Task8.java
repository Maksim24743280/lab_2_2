package ru.university.lab2.strings;

import java.util.Scanner;
import ru.university.lab2.arrays.Task5;
import ru.university.lab2.arrays.Task6;
import ru.university.lab2.numbers.Task1;
import ru.university.lab2.numbers.Task2;
import ru.university.lab2.numbers.Task3;
import ru.university.lab2.numbers.Task7;

public class Task8 {
    private static final String HELP_TEXT = """
            ==================================================
            СПРАВКА ПО ЛАБОРАТОРНОЙ РАБОТЕ №1 (JDK 25)
            Выберите номер задания от 1 до 7 для запуска демонстрации
            всех его подпунктов, либо введите 0 для выхода из программы.
            Доступные разделы:
              1 — Целочисленные ловушки и переполнение
              2 — Вещественная арифметика (IEEE 754)
              3 — Побитовые операции и сдвиги
              4 — Обработка текста (String и char[])
              5 — Одномерные массивы и ручная сортировка
              6 — Многомерные массивы (матрицы)
              7 — Перегрузка методов, varargs и рекурсия
              0 — Выход
            ==================================================
            """;

    public void run() {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n" + HELP_TEXT);
            System.out.print("Введите номер задания (0-7): ");

            if (!scanner.hasNextInt()) {
                String invalidInput = scanner.next();
                System.out.println("Ошибка ввода: \"" + invalidInput + "\" не является числом. Введите цифру от 0 до 7.");
                continue;
            }

            choice = scanner.nextInt();

            String statusMessage = switch (choice) {
                case 1 -> {
                    new Task1().run();
                    yield "Задание №1 успешно выполнено.";
                }
                case 2 -> {
                    new Task2().run();
                    yield "Задание №2 успешно выполнено.";
                }
                case 3 -> {
                    new Task3().run();
                    yield "Задание №3 успешно выполнено.";
                }
                case 4 -> {
                    new Task4().run();
                    yield "Задание №4 успешно выполнено.";
                }
                case 5 -> {
                    new Task5().run();
                    yield "Задание №5 успешно выполнено.";
                }
                case 6 -> {
                    new Task6().run();
                    yield "Задание №6 успешно выполнено.";
                }
                case 7 -> {
                    new Task7().run();
                    yield "Задание №7 успешно выполнено.";
                }
                case 0 -> "Завершение работы программы. До свидания!";
                default -> "Число вне диапазона! Пожалуйста, выберите от 0 до 7.";
            };

            System.out.println(statusMessage);
        } while (choice != 0);
    }
}
