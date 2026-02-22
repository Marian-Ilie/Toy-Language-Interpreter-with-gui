package model.adt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MyList<T> implements MyIList<T>{
    private final List<T> list;
    public MyList() {
        this.list = new ArrayList<>();
    }

    @Override
    public void add(T value){
        list.add(value);
    }

    @Override
    public List<T> getAll() {
        return Collections.unmodifiableList(list);
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
