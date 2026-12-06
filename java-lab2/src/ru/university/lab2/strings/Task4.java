package ru.university.lab2.strings;

public class Task4 {
    public void run() {
        subtask1Palindrome();
        subtask2ReverseWords();
        subtask3CountCharacters();
        subtask4CaesarCipher();
        subtask5LongestWord();
    }

    private void subtask1Palindrome() {
        System.out.println("=== Подзадача 1: Палиндром ===");
        String[] tests = {"А роза упала на лапу Азора!", "Madam, I'm Adam", "Привет мир"};
        for (String s : tests) {
            System.out.println("\"" + s + "\" -> " + isPalindrome(s));
        }
    }

    private boolean isPalindrome(String text) {
        char[] chars = text.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (!Character.isLetterOrDigit(chars[left])) {
                left++;
            } else if (!Character.isLetterOrDigit(chars[right])) {
                right--;
            } else {
                if (Character.toLowerCase(chars[left]) != Character.toLowerCase(chars[right])) {
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }

    private void subtask2ReverseWords() {
        System.out.println("\n=== Подзадача 2: Разворот порядка слов ===");
        String sentence = "кот съел мышь";
        System.out.println("Исходная строка: \"" + sentence + "\"");
        System.out.println("Разворот слов:   \"" + reverseWordOrder(sentence) + "\"");
    }

    private String reverseWordOrder(String text) {
        char[] chars = text.toCharArray();
        StringBuilder result = new StringBuilder();
        int end = chars.length;

        for (int i = chars.length - 1; i >= 0; i--) {
            if (chars[i] == ' ') {
                if (i + 1 < end) {
                    if (result.length() > 0) {
                        result.append(' ');
                    }
                    result.append(chars, i + 1, end - (i + 1));
                }
                end = i;
            }
        }
        if (end > 0) {
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(chars, 0, end);
        }
        return result.toString();
    }

    private void subtask3CountCharacters() {
        System.out.println("\n=== Подзадача 3: Подсчёт символов за один проход ===");
        String text = "Hello World 123! Привет 456";
        char[] chars = text.toCharArray();

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        String allVowels = "aeiouyаеёиоуыэюя";

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c == ' ') {
                spaces++;
            } else if (Character.isDigit(c)) {
                digits++;
            } else if (Character.isLetter(c)) {
                char lower = Character.toLowerCase(c);
                if (allVowels.indexOf(lower) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Текст: \"" + text + "\"");
        System.out.println("Гласные: " + vowels + ", Согласные: " + consonants
                + ", Цифры: " + digits + ", Пробелы: " + spaces);
    }

    private void subtask4CaesarCipher() {
        System.out.println("\n=== Подзадача 4: Шифр Цезаря ===");
        String original = "Hello, World! Java 25";
        int shift = 3;
        String encrypted = caesarEncrypt(original, shift);
        String decrypted = caesarDecrypt(encrypted, shift);

        System.out.println("Исходный:       " + original);
        System.out.println("Зашифрованный:  " + encrypted);
        System.out.println("Расшифрованный: " + decrypted);
    }

    private String caesarEncrypt(String text, int shift) {
        char[] chars = text.toCharArray();
        int normalizedShift = ((shift % 26) + 26) % 26;

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c >= 'A' && c <= 'Z') {
                chars[i] = (char) ('A' + (c - 'A' + normalizedShift) % 26);
            } else if (c >= 'a' && c <= 'z') {
                chars[i] = (char) ('a' + (c - 'a' + normalizedShift) % 26);
            }
        }
        return new String(chars);
    }

    private String caesarDecrypt(String text, int shift) {
        return caesarEncrypt(text, -shift);
    }

    private void subtask5LongestWord() {
        System.out.println("\n=== Подзадача 5: Поиск самого длинного слова ===");
        String text = "Java — это объектно-ориентированный язык программирования";
        char[] chars = text.toCharArray();

        int bestStart = 0;
        int bestLength = 0;
        int currentStart = -1;

        for (int i = 0; i <= chars.length; i++) {
            boolean isWordChar = (i < chars.length) && (Character.isLetterOrDigit(chars[i]) || chars[i] == '-');
            if (isWordChar) {
                if (currentStart == -1) {
                    currentStart = i;
                }
            } else {
                if (currentStart != -1) {
                    int currentLength = i - currentStart;
                    if (currentLength > bestLength) {
                        bestLength = currentLength;
                        bestStart = currentStart;
                    }
                    currentStart = -1;
                }
            }
        }

        String longest = new String(chars, bestStart, bestLength);
        System.out.println("Текст: \"" + text + "\"");
        System.out.println("Самое длинное слово: \"" + longest + "\" (длина: " + bestLength + ")");
    }
}
