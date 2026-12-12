package pract5;

import pract5.inheritance.MyStack;

import java.util.Scanner;

public class MyStackDemo {
    public static void main(String[] args) {
        MyStack stack = new MyStack();
        pract5.composition.MyStack original = new pract5.composition.MyStack();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Введите пять строк (по одной на строку).");
            for (int index = 0; index < 5; index++) {
                if (!scanner.hasNextLine()) {
                    System.out.println("Ввод завершился раньше, чем было введено пять строк.");
                    return;
                }
                String line = scanner.nextLine();
                stack.push(line);
                original.push(line);
            }
        }

        System.out.println("Строки в обратном порядке");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }

        pract5.composition.MyStack copy = original.clone();
        copy.pop();
        System.out.println("После удаления элемента из копии");
        System.out.println("Размер исходного стека = " + original.getSize());
        System.out.println("Размер копии = " + copy.getSize());
    }
}
