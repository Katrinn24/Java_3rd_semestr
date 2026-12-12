package pract5.inheritance;

import java.util.ArrayList;

public class MyStack extends ArrayList<Object> {
    public int getSize() {
        return size();
    }

    public void push(Object value) {
        add(value);
    }

    public Object peek() {
        return getLast();
    }

    public Object pop() {
        return removeLast();
    }
}
