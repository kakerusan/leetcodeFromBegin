package 不同字符的最小子序列;


class Solution {
    public String smallestSubsequence(String s) {
        // store数组用于标记每个字符是否已经出现在结果中，true表示已出现
        boolean[] store = new boolean[26];

        // lastIndex数组用于记录每个字符在字符串中最后出现的位置
        int[] lastIndex = new int[26];

        // 将输入字符串转换为字符数组，便于按索引访问
        char[] charArray = s.toCharArray();

        // 记录每个字符最后出现的位置
        for (int i = 0; i < s.length(); i++) {
            lastIndex[charArray[i] - 'a'] = i;
        }

        // 使用StringBuilder来构建最终的结果字符串
        StringBuilder stringBuilder = new StringBuilder();

        // 遍历输入字符串中的每个字符
        for (int i = 0; i < charArray.length; i++) {
            // 获取当前字符
            char c = charArray[i];

            // 如果当前字符还没有被加入到结果中
            if (!store[c - 'a']) {
                // 当满足以下条件时，需要从结果中删除之前的字符：
                // 1. 结果不为空
                // 2. 当前字符的字典序小于结果中的最后一个字符
                // 3. 结果中的最后一个字符在后面还会出现
                while (!stringBuilder.isEmpty() &&
                        c < stringBuilder.charAt(stringBuilder.length() - 1) &&
                        i < lastIndex[stringBuilder.charAt(stringBuilder.length() - 1) - 'a']) {
                    // 获取要删除的字符
                    char removedChar = stringBuilder.charAt(stringBuilder.length() - 1);

                    // 从结果中删除最后一个字符
                    stringBuilder.deleteCharAt(stringBuilder.length() - 1);

                    // 将被删除的字符标记为未使用
                    store[removedChar - 'a'] = false;
                }

                // 将当前字符添加到结果中
                stringBuilder.append(c);

                // 标记当前字符为已使用
                store[c - 'a'] = true;
            }
        }

        // 返回最终的结果字符串
        return stringBuilder.toString();
    }
}
