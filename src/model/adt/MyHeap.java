package model.adt;

import java.util.HashMap;
import java.util.Map;
import model.value.IValue;
import exception.MyException;

public class MyHeap implements MyIHeap{
    private Map<Integer,IValue> heap;
    private int nextFree;

    public MyHeap(){
        this.heap = new HashMap<>();
        this.nextFree = 1;
    }

    @Override
    public int allocate(IValue value) {
        int address = nextFree;
        heap.put(address, value);
        nextFree++;
        return address;
    }

    @Override
    public IValue get(int address) {
        return heap.get(address);
    }

    @Override
    public void update(int address, IValue value) throws MyException{
        if(!heap.containsKey(address)){
            throw new MyException("Heap Error: Address "+ address+" not found");
        }
        heap.put(address, value);

    }

    @Override
    public boolean containsKey(int address) {
        return heap.containsKey(address);
    }

    @Override
    public Map<Integer, IValue> getContent() {
        return heap;
    }

    @Override
    public void setContent(Map<Integer, IValue> content) {
        this.heap = content;
        int max = 0;
        for (int k : content.keySet())
            if (k > max) max = k;
        this.nextFree = max + 1;
    }

    @Override
    public int getNextFree() {
        return nextFree;
    }

    @Override
    public void setNextFree(int nextFree) {
        this.nextFree = nextFree;
    }

    @Override
    public String toString() {
        return heap.toString();
    }
}
