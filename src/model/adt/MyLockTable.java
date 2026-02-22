package model.adt;

import java.util.HashMap;
import java.util.Map;
import exception.MyException;

public class MyLockTable implements MyILockTable {
    private Map<Integer, Integer> lockTable;
    private int freeLocation = 0;

    public MyLockTable() {
        this.lockTable = new HashMap<>();
    }

    @Override
    public int getFreeValue() {
        synchronized (this) {
            freeLocation++;
            return freeLocation;
        }
    }

    @Override
    public void put(int key, int value) {
        synchronized (this) {
            lockTable.put(key, value);
        }
    }

    @Override
    public int get(int key) throws MyException {
        synchronized (this) {
            if(!lockTable.containsKey(key)) {
                throw new MyException("The LockTable Key was not found");
            }
            return lockTable.get(key);
        }
    }

    @Override
    public boolean contains(int key) {
        synchronized (this) {
            return lockTable.containsKey(key);
        }
    }

    @Override
    public void update(int key, int value) throws MyException {
        synchronized (this) {
            if(!lockTable.containsKey(key))
                throw new MyException("The LockTable Key was not found");
            lockTable.put(key, value);
        }
    }

    @Override
    public void setContent(Map<Integer, Integer> content) {
        synchronized (this) {
            this.lockTable = content;
        }

    }

    @Override
    public Map<Integer, Integer> getContent() {
        synchronized (this) {
            return lockTable;
        }
    }

    @Override
    public String toString() {
        return lockTable.toString();
    }
}
