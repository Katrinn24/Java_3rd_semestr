package pract5.arraystack;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class GenericStack<E> {
    private Object[] elements = new Object[4];
    private int size;

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void push(E value) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return (E) elements[size - 1];
    }

    public E pop() {
        E value = peek();
        size--;
        elements[size] = null;
        return value;
    }

    @Override
    public String toString() {
        return "Стек " + Arrays.toString(Arrays.copyOf(elements, size));
    }
}
