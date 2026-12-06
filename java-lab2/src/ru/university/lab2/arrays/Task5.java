package ru.university.lab2.arrays;

import java.util.Arrays;

public class Task5 {
    public void run() {
        int[] numbers = subtask1CreateRandomArray(10);
        subtask2Stats(numbers);
        subtask3SortManual(numbers);
        subtask4CompareArrays();
    }

    private int[] subtask1CreateRandomArray(int size) {
        System.out.println("=== Подзадача 1: Случайный массив ===");
        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() * 100);
        }
        System.out.println("Сгенерированный массив: " + arrayToString(array));
        return array;
    }

    private void subtask2Stats(int[] array) {
        System.out.println("\n=== Подзадача 2: Минимум, максимум и среднее ===");
        int min = array[0];
        int max = array[0];
        long sum = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
            sum += array[i];
        }

        double average = (double) sum / array.length;
        System.out.println("Минимум: " + min);
        System.out.println("Максимум: " + max);
        System.out.println("Среднее арифметическое: " + average);
    }

    private void subtask3SortManual(int[] original) {
        System.out.println("\n=== Подзадача 3: Ручная сортировка выбором ===");
        int[] copy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i];
        }

        System.out.println("До сортировки:    " + arrayToString(copy));

        //Выбран алгоритм сортировки выбором (Selection Sort) со сложностью O(N^2) по времени и O(1) по памяти
        for (int i = 0; i < copy.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < copy.length; j++) {
                if (copy[j] < copy[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = copy[i];
                copy[i] = copy[minIndex];
                copy[minIndex] = temp;
            }
        }

        System.out.println("После сортировки: " + arrayToString(copy));
    }

    private void subtask4CompareArrays() {
        System.out.println("\n=== Подзадача 4: Сравнение и присваивание массивов ===");
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};

        //arr1.equals(arr2) сравнивает ссылки объектов как оператор == и возвращает false для двух разных массивов
        System.out.println("arr1.equals(arr2) -> " + arr1.equals(arr2));
        //Arrays.equals(arr1, arr2) сравнивает длины и содержимое массивов поэлементно и возвращает true
        System.out.println("Arrays.equals(arr1, arr2) -> " + Arrays.equals(arr1, arr2));

        //arr1 = arr2 копирует ссылку: теперь обе переменные указывают на один и тот же массив в памяти
        arr1 = arr2;
        System.out.println("После arr1 = arr2: arr1 == arr2 -> " + (arr1 == arr2));
    }

    private String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
