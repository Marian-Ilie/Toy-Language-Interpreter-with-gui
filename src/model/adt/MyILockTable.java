package model.adt;

import java.util.Map;
import exception.MyException;
import model.statement.IStmt;

public interface MyILockTable {
    int getFreeValue();
    void put(int key, int value);
    int get(int key) throws MyException;
    boolean contains(int key);
    void update(int key, int value) throws MyException;
    void setContent(Map<Integer, Integer> content);
    Map<Integer, Integer> getContent();
}
