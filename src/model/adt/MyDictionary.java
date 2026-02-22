package model.adt;

import exception.ADTException;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

public class MyDictionary<K, V> implements MyIDictionary<K, V> {
    private final Map<K, V> map;
    public MyDictionary() {
        this.map=new HashMap<>();
    }

    @Override
    public V lookup(K key)throws ADTException {
        if(!map.containsKey(key)){
            throw new ADTException("Variable " + key+ " not found");
        }
        return map.get(key);
    }

    @Override
    public void put(K key, V value){
        map.put(key,value);
    }

    @Override
    public boolean isDefined(K key){
        return map.containsKey(key);
    }

    @Override
    public void update(K key, V value)throws ADTException {
        if(!map.containsKey(key))throw new ADTException("Variable " + key+ " not found for update-ing");{}
        map.put(key,value);
    }

    @Override
    public Map<K,V> getContent() {
        return Collections.unmodifiableMap(map);
    }

    @Override
    public String toString(){
        return map.toString();
    }

    @Override
    public MyIDictionary<K, V> deepCopy() {
        MyDictionary<K, V> copy = new MyDictionary<>();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            copy.put(entry.getKey(), entry.getValue());
        }
        return copy;
    }

}
