package LRU缓存机制;

import java.util.LinkedHashMap;
import java.util.Map;


class LRUCache {
    private final LinkedHashMap<Integer, Integer> cache;
    private final int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        // 使用LinkedHashMap的access-order模式实现LRU
        this.cache = new LinkedHashMap<Integer, Integer>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                // 当缓存大小超过容量时，自动移除最老的条目
                return size() > LRUCache.this.capacity;
            }
        };
    }

    public int get(int key) {
        // 如果key不存在，返回-1
        // 否则返回对应的value，并将该条目标记为最近使用
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        // 直接put即可，LinkedHashMap会自动处理LRU逻辑
        cache.put(key, value);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */