package model.adt;

import model.value.StringValue;
import exception.ADTException;
import java.io.BufferedReader;
import java.util.Map;

public interface MyIFileTable {
    BufferedReader lookup(StringValue key) throws ADTException;
    void put(StringValue key, BufferedReader value);
    boolean isDefined(StringValue key) throws ADTException;
    void remove(StringValue key) throws ADTException;
    Map<StringValue, BufferedReader> getContent();
    String toString();
}
