package pract5;

import pract5.inheritance.GenericStack;

import java.util.Scanner;

public class GenericStackDemo {
    public static void main(String[] args) {
        GenericStack<String> stack = new GenericStack<>();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите пять строк (по одной на строку).");
            for (int index = 0; index < 5; index++) {
                if (!scanner.hasNextLine()) {
                    System.out.println("Ввод завершился раньше, чем было введено пять строк.");
                    return;
                }
                stack.push(scanner.nextLine());
            }
        }

        System.out.println("Строки в обратном порядке");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}
