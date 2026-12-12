package pract5.inheritance;

import java.util.ArrayList;

public class GenericStack<E> extends ArrayList<E> {
    public int getSize() {
        return size();
    }

    public void push(E value) {
        add(value);
    }

    public E peek() {
        return getLast();
    }

    public E pop() {
        return removeLast();
    }
}
