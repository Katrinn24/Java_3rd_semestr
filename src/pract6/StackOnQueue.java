package pract6;

import java.util.ArrayDeque;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.StringJoiner;

public class StackOnQueue {
    private final Queue<Integer> queue = new ArrayDeque<>();

    public void push(int x) {
        int previousSize = queue.size();
        queue.offer(x);

        // Переносим старые элементы в конец, чтобы новый оказался первым.
        for (int i = 0; i < previousSize; i++) {
            queue.offer(queue.poll());
        }
    }

    public int pop() {
        Integer value = queue.poll();
        if (value == null) {
            throw new NoSuchElementException("Стек пуст");
        }
        return value;
    }

    public int top() {
        Integer value = queue.peek();
        if (value == null) {
            throw new NoSuchElementException("Стек пуст");
        }
        return value;
    }

    public boolean empty() {
        return queue.isEmpty();
    }

    @Override
    public String toString() {
        StringJoiner elements = new StringJoiner(", ", "[", "]");
        int size = queue.size();

        // Полный оборот возвращает элементы в исходный порядок.
        for (int i = 0; i < size; i++) {
            Integer value = queue.poll();
            elements.add(value.toString());
            queue.offer(value);
        }

        return elements.toString();
    }
}
