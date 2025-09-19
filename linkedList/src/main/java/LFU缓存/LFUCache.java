package LFU缓存;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

class LFUCache {
    // 容量
    private final int capacity;
    // 当前缓存大小
    private int size;
    // 存储键值对
    private final Map<Integer, Integer> keyToValue;
    // 存储键对应的频率
    private final Map<Integer, Integer> keyToFreq;
    // 存储频率对应的键集合，使用LinkedHashSet保证LRU顺序
    private final Map<Integer, LinkedHashSet<Integer>> freqToKeys;
    // 记录最小频率
    private int minFreq;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.minFreq = 0;
        this.keyToValue = new HashMap<>();
        this.keyToFreq = new HashMap<>();
        this.freqToKeys = new HashMap<>();
    }

    public int get(int key) {
        // 如果键不存在，返回-1
        if (!keyToValue.containsKey(key)) {
            return -1;
        }

        // 增加键的频率
        increaseFreq(key);
        // 返回值
        return keyToValue.get(key);
    }

    public void put(int key, int value) {
        // 边界情况：容量为0，直接返回
        if (capacity == 0) {
            return;
        }

        // 如果键已存在，更新值并增加频率
        if (keyToValue.containsKey(key)) {
            keyToValue.put(key, value);
            increaseFreq(key);
            return;
        }

        // 如果缓存已满，需要删除最不常用的键
        if (size == capacity) {
            removeMinFreqKey();
        }

        // 插入新键值对
        keyToValue.put(key, value);
        keyToFreq.put(key, 1);
        freqToKeys.putIfAbsent(1, new LinkedHashSet<>());
        freqToKeys.get(1).add(key);
        size++;
        // 新键的频率为1，所以最小频率重置为1
        minFreq = 1;
    }

    // 增加键的频率
    private void increaseFreq(int key) {
        int freq = keyToFreq.get(key);
        // 更新频率映射
        keyToFreq.put(key, freq + 1);
        // 从当前频率的键集合中移除
        freqToKeys.get(freq).remove(key);
        // 如果当前频率集合为空，删除该频率映射
        if (freqToKeys.get(freq).isEmpty()) {
            freqToKeys.remove(freq);
            // 如果删除的是最小频率，更新最小频率
            if (freq == minFreq) {
                minFreq++;
            }
        }
        // 将键添加到新频率的集合中
        freqToKeys.putIfAbsent(freq + 1, new LinkedHashSet<>());
        freqToKeys.get(freq + 1).add(key);
    }

    // 删除频率最低的键
    private void removeMinFreqKey() {
        // 获取最小频率的键集合
        LinkedHashSet<Integer> keyList = freqToKeys.get(minFreq);
        // 选择最先插入的键（LRU策略）
        int deletedKey = keyList.iterator().next();

        // 从键集合中删除
        keyList.remove(deletedKey);
        // 如果该频率的键集合为空，删除映射
        if (keyList.isEmpty()) {
            freqToKeys.remove(minFreq);
        }

        // 从其他映射中删除该键
        keyToValue.remove(deletedKey);
        keyToFreq.remove(deletedKey);
        size--;
    }
}


/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */