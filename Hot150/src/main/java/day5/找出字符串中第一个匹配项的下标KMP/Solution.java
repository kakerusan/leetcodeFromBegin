package day5.找出字符串中第一个匹配项的下标KMP;

class Solution {
    public static void main(String[] args) {
     System.out.println(new Solution().strStr("hello", "ll"));
     System.out.println(new Solution().strStr("a", "a"));
    }
    // KMP算法
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0||n < m) {
            return 0;
        }
        if (n == m){
           return haystack.equals(needle)?0:-1;
        }
        int[] pi = new int[m];
        getNext(needle, pi);

        int haystackIndex = 0;
        int needleIndex = 0;
        while (haystackIndex < n){

            if (haystack.charAt(haystackIndex) == needle.charAt(needleIndex)) {
                haystackIndex++;
                needleIndex++;
            }else if (needleIndex > 0) {
                needleIndex = pi[needleIndex - 1];
            }
            else {
                haystackIndex++;
            }
            // 匹配成功 要在最后进行
            if (needleIndex == m) {
                return haystackIndex - needleIndex;
            }
        }
        return -1;
        
    }


    private void getNext(String needle, int[] pi) {
        int previous = 0;
        char[] charArray = needle.toCharArray();
        pi[0] = 0;
        for (int i = 1; i < charArray.length; i++) {
            // 匹配失败           回退到previous的上一个字符  与  现在的  比较  直到previous的字符与i的字符相同或者previous为0
            while (previous > 0 && charArray[previous] != charArray[i]) {
                previous = pi[previous - 1];
            }
            if (charArray[previous] == charArray[i]) {
                previous++;
            }
            pi[i] = previous;
        }
    }
}