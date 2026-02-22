package model.adt;

import model.value.StringValue;
import exception.ADTException;
import java.io.BufferedReader;
import java.util.Map;
import java.util.HashMap;

public class MyFileTable implements MyIFileTable {
    private final Map<StringValue, BufferedReader> table;
    public MyFileTable() {
        this.table = new HashMap<>();
    }

    @Override
    public BufferedReader lookup(StringValue key) throws ADTException {
        if(!table.containsKey(key))
            throw new ADTException("Key not found in this FileTable: "+key.getVal());
        return table.get(key);
    }

    @Override
    public void put(StringValue key, BufferedReader value) {
        table.put(key, value);
    }

    @Override
    public boolean isDefined(StringValue key) throws ADTException {
        return table.containsKey(key);
    }

    @Override
    public void remove(StringValue key) throws ADTException {
        if(!(table.containsKey(key)))
            throw new ADTException("Key not found in this FileTable: "+key.getVal());
        table.remove(key);
    }

    @Override
    public Map<StringValue, BufferedReader> getContent() {
        return table;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<StringValue, BufferedReader> entry : table.entrySet()) {
            sb.append(entry.getKey().getVal()).append("\n");
        }
        return sb.toString();
    }
}
