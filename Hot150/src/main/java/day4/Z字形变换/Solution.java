package day4.Z字形变换;

class Solution {
    public static void main(String[] args) {
        System.out.println(new Solution().convert("PAYPALISHIRING", 3));
        System.out.println(new Solution().convert("PAYPALISHIRING", 4));
    }

    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows == 0 || numRows > s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        //初始化StringBuilder
        for (int i = 0; i < rows.length; i++) {
            rows[i] = new StringBuilder();
        }
        // 确定每行字符的索引
        int group = numRows * 2 - 2;
        char[] charArray = s.toCharArray();

        // 遍历字符串
        for (int i = 0; i < charArray.length; i++) {
            if (i % group < numRows){
                rows[i % group].append(charArray[i]);
            }
            else {
                rows[group - i % group].append(charArray[i]);
            }
        }
        //组装结果
        StringBuilder res = new StringBuilder();
        for (StringBuilder row : rows) {
            res.append(row);
        }
        return res.toString();
    }
}