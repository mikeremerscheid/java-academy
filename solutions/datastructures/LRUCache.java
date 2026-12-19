package datastructures;

import java.util.*;
import java.util.concurrent.*;

/** Exercise 36: LRU CACHE. See lessons/36.md. */
public class LRUCache {
    private final int capacity; private final Map<Integer,Integer> map;
    public LRUCache(int capacity){if(capacity<0)throw new IllegalArgumentException();this.capacity=capacity;map=new LinkedHashMap<>(16,0.75f,true);}
    public int get(int key){return map.getOrDefault(key,-1);}
    public void put(int key,int value){map.put(key,value);if(map.size()>capacity)map.remove(map.keySet().iterator().next());}
}
