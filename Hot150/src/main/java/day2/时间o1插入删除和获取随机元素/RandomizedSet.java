package day2.时间o1插入删除和获取随机元素;

import java.util.HashMap;
import java.util.Map;

class RandomizedSet {
    private final Map<Integer, Integer> map;

    public RandomizedSet() {
        map = new HashMap<>();
    }

    public boolean insert(int val) {
        if (map.containsKey(val)) {
            return false;
        }
        map.put(val, map.size());
        return true;
    }

    public boolean remove(int val) {
        if (map.containsKey(val)) {
            map.remove(val);
            return true;
        } else {
            return false;
        }

    }

    public int getRandom() {
        int index = (int) (Math.random() * map.size());
        return (int) map.keySet().toArray()[index];
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */