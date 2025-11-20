package LRU缓存;

import java.util.LinkedHashMap;

class LRUCache {
    LinkedHashMap<Integer, Integer> cache;
    int capacity;

    public LRUCache(int capacity) {
        this.cache = new LinkedHashMap<>(capacity, 0.75F, true);
        this.capacity = capacity;
    }

    public int get(int key) {
        return cache.getOrDefault(key,-1);

    }

    public void put(int key, int value) {
        cache.put(key,value);
        if (cache.size()>capacity){
            cache.remove(cache.keySet().iterator().next());
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */