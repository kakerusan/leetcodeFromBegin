package starStudio.搜索旋转排序数组;

import junit.framework.TestCase;
import org.junit.Test;

public class SolutionTest extends TestCase {

    @Test
    public void testSearch() {

        Solution solution = new Solution();
        int[] nums = {4,5,6,7,0,1,2};
        int i = solution.search(nums, 0);
        System.out.println(i);
    }
}