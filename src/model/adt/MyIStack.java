package model.adt;

import exception.ADTException;

import java.util.List;

public interface MyIStack<T> {
    void push(T value);
    T pop() throws ADTException;
    T peek() throws ADTException;
    boolean isEmpty();
    List<T> getContent();
    String toString();
}