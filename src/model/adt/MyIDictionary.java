package model.adt;

import exception.ADTException;
import java.util.Map;

public interface MyIDictionary<K, V>{
    V lookup(K key)throws ADTException;
    void put(K key, V value);
    boolean isDefined(K key);
    void update(K key, V value)throws ADTException;
    Map<K,V> getContent();
    String toString();
    MyIDictionary<K, V> deepCopy();

}
