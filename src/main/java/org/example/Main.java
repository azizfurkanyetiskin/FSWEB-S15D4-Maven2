package org.example;

import java.util.Locale;
import java.util.Stack;

public class Main {

    public static boolean checkForPalindrome(String text) {

        String cleaned = text
                .replaceAll("[^a-zA-Z0-9]", "")
                .toLowerCase(Locale.ROOT);

        Stack<Character> stack = new Stack<>();

        for (char c : cleaned.toCharArray()) {
            stack.push(c);
        }

        StringBuilder reversed = new StringBuilder();

        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println("TEXT     : " + text);
        System.out.println("CLEANED  : " + cleaned);
        System.out.println("REVERSED : " + reversed);
        System.out.println("RESULT   : " + cleaned.equals(reversed.toString()));

        return cleaned.equals(reversed.toString());
    }

    public static String convertDecimalToBinary(int number) {

        if (number == 0) {
            return "0";
        }

        Stack<Integer> stack = new Stack<>();

        while (number > 0) {
            stack.push(number % 2);
            number /= 2;
        }

        StringBuilder binary = new StringBuilder();

        while (!stack.isEmpty()) {
            binary.append(stack.pop());
        }

        return binary.toString();
    }
}