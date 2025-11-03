package day6.快乐数;

class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = getNext(n);

        // 快慢指针相遇时退出循环
        while (fast != 1 && slow != fast) {
            slow = getNext(slow);
            fast = getNext(getNext(fast));
        }
        return fast == 1;
    }

    // 计算一个数的每位平方和
    private int getNext(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit;
            num /= 10;
        }
        return sum;
    }

}
