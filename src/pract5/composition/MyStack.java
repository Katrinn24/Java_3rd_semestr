package pract5.composition;

import java.util.ArrayList;

public class MyStack implements Cloneable {
    private ArrayList<Object> list = new ArrayList<>();

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int getSize() {
        return list.size();
    }

    public Object peek() {
        return list.getLast();
    }

    public Object pop() {
        return list.removeLast();
    }

    public void push(Object value) {
        list.add(value);
    }

    @Override
    public MyStack clone() {
        try {
            MyStack copy = (MyStack) super.clone();
            copy.list = new ArrayList<>(list);
            return copy;
        } catch (CloneNotSupportedException exception) {
            throw new AssertionError(exception);
        }
    }
}
