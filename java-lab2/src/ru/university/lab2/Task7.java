package ru.university.lab2.numbers;

public class Task7 {
    public void run() {
        subtask1Overloading();
        subtask2Varargs();
        subtask3And4PowerComparison();
    }

    private void subtask1Overloading() {
        System.out.println("=== Подзадача 1: Перегрузка метода print ===");
        print(42);
        print(3.1415);
        print("Привет, Java 25!");
        print(new int[]{10, 20, 30});
    }

    private void print(int value) {
        System.out.println("Вызван print(int): " + value);
    }

    private void print(double value) {
        System.out.println("Вызван print(double): " + value);
    }

    private void print(String value) {
        System.out.println("Вызван print(String): \"" + value + "\"");
    }

    private void print(int[] values) {
        System.out.print("Вызван print(int[]): [");
        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i] + (i < values.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }

    private void subtask2Varargs() {
        System.out.println("\n=== Подзадача 2: Метод с varargs (int... numbers) ===");
        System.out.println("sum(1, 2, 3, 4) = " + sum(1, 2, 3, 4));
        System.out.println("sum() с 0 аргументов = " + sum());
        int[] preset = {10, 20, 30};
        System.out.println("sum(new int[]{10, 20, 30}) = " + sum(preset));
    }

    private int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    private void subtask3And4PowerComparison() {
        System.out.println("\n=== Подзадача 3: Возведение в степень (рекурсия vs цикл vs Math.pow) ===");
        double[] bases = {2.0, 3.0, 5.0};
        int[] exponents = {0, 1, 4};

        for (int i = 0; i < bases.length; i++) {
            double base = bases[i];
            int exp = exponents[i];
            double recResult = powerRecursive(base, exp);
            double iterResult = powerIterative(base, exp);
            double stdResult = Math.pow(base, exp);

            System.out.println(base + "^" + exp + " -> рекурсия: " + recResult
                    + " | цикл: " + iterResult + " | Math.pow: " + stdResult);
        }
    }

    private double powerRecursive(double base, int exp) {
        if (exp == 0) {
            return 1.0;
        }
        return base * powerRecursive(base, exp - 1);
    }

    private double powerIterative(double base, int exp) {
        double result = 1.0;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }
}
