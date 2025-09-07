package starStudio.寻找旋转排序数组中的最小值;

import junit.framework.TestCase;

public class SoulutionTest extends TestCase {
    public void testFindMin() {
        Soulution soulution = new Soulution();
        int[] nums = {2,3,4,1,1};
        int min = soulution.findMin(nums);
        System.out.println(min);
    }

}