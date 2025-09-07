package 滑动窗口.替换后的最长重复字符;

class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;
        int[] count = new int[26];
        int maxCount = 0;
        int res = 0;
        while (right < s.length()) {
            count[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, count[s.charAt(right) - 'A']);
            right++;
            if (right - left - maxCount > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }
            res = Math.max(res, right - left);
        }
        return res;
    }
    public int characterReplacement2(String s, int k) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int left = 0;
        // 记录当前窗口中字符出现的最大次数
        int maxCount = 0;
        // 记录当前窗口中字符出现的次数。最后返回
        int maxLength = 0;
        int[] count = new int[26];
        char[] chars = s.toCharArray(); // 转换为字符数组，避免重复调用charAt

        for (int right = 0; right < chars.length; right++) {
            // 更新当前字符的计数
            int charIndex = chars[right] - 'A';
            count[charIndex]++;
            maxCount = Math.max(maxCount, count[charIndex]);

            // 如果需要替换的字符数超过k，则移动左指针
            //核心比较 如果窗口大于k，则移动左指针
            while (right - left + 1 - maxCount > k) {
                count[chars[left] - 'A']--;
                left++;
            }

            // 更新最大长度
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.characterReplacement("ABAB", 2));
    }
}