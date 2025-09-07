package 搜索旋转排序数组;

import org.junit.Test;
import starStudio.搜索旋转排序数组.Solution;


public class SolutionTest {

    @Test
    public void test() {
        Solution solution = new Solution();
        int[] nums = {4,5,6,7,0,1,2};
        int target = 0;
        int result = solution.search(nums, target);
        System.out.println(result);
    }


    @Test
    public void test2() {
        Solution solution = new Solution();
        int[] nums = {3,1};
        int target = 3;
        int result = solution.search(nums, target);
        System.out.println(result);
    }
    @Test
    public void test3() {
        Solution solution = new Solution();
        int[] nums = {1,3};
        int target = 3;
        int result = solution.search(nums, target);
        System.out.println(result);
    }
}
