import org.junit.Test;
import starStudio.在排序数组中查找元素的第一个和最后一个位置.Solution;
import starStudio.在排序数组中查找元素的第一个和最后一个位置.Solution1;

import java.lang.annotation.Target;

public class test {
    @Test
    public void test() {
        int[] ints = new Solution1().searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8
        );
        for (int anInt : ints) {
            System.out.println(anInt);
        }

    }
}
