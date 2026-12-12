package pract5;

import pract5.arraystack.GenericStack;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> values = new ArrayList<>(List.of(3, 1, 3, 2, 1));
        System.out.println("Исходный список " + values);
        System.out.println("Список без повторов " + ArrayAlgorithms.removeDuplicates(values));

        String[] words = {"кот", "лиса", "панда"};
        System.out.println("Индекс слова «лиса» = " + ArrayAlgorithms.linearSearch(words, "лиса"));
        System.out.println("Индекс слова «волк» = " + ArrayAlgorithms.linearSearch(words, "волк"));

        Circle[] circles = {new Circle(2), new Circle(5), new Circle(3)};
        System.out.println("Наибольший радиус = " + ArrayAlgorithms.max(circles).getRadius());

        Integer[][] matrix = {{-4, -2, -7}, {-8, -3, -1}};
        System.out.println("Максимум в двумерном массиве = " + ArrayAlgorithms.max(matrix));

        GenericStack<Integer> stack = new GenericStack<>();
        for (int value = 1; value <= 5; value++) {
            stack.push(value);
        }
        System.out.println(stack + " после расширения массива");
        System.out.println("На вершине " + stack.peek());
        System.out.println("Сняли " + stack.pop());
        System.out.println("Осталось элементов " + stack.getSize());
    }
}
