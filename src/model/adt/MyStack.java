package model.adt;

import exception.ADTException;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class MyStack<T> implements MyIStack<T> {
    private final Stack<T> stack;
    public MyStack() {
        this.stack = new Stack<>();
    }

    @Override
    public void push(T v) {
        stack.push(v);
    }

    @Override
    public T pop() throws ADTException {
        if (stack.isEmpty())
            throw new ADTException("Stack is empty");
        return stack.pop();
    }

    @Override
    public T peek() throws ADTException {
        if (stack.isEmpty())
            throw new ADTException("Stack is empty");
        return stack.peek();
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public List<T> getContent() {
        List<T> list = new ArrayList<>();
        for (int i = stack.size() - 1; i >= 0; i--) {
            list.add(stack.get(i));
        }
        return list;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (stack.isEmpty()) {
            sb.append("[empty]\n");
        } else {
            for (int i = stack.size() - 1; i >= 0; i--) {
                sb.append(stack.get(i).toString()).append("\n");
            }
        }
        return sb.toString();
    }
}