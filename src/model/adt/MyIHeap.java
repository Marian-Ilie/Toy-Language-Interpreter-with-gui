package model.adt;

import java.util.Map;
import exception.MyException;
import model.value.IValue;

public interface MyIHeap {

    int allocate(IValue value);
    IValue get(int address);
    void update(int address, IValue value) throws MyException;
    boolean containsKey(int address);
    Map<Integer,IValue> getContent();
    void setContent(Map<Integer,IValue> content);
    int getNextFree();
    void setNextFree(int nextFree);

}
