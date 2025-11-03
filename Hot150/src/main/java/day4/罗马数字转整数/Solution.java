package day4.罗马数字转整数;

class Solution {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.romanToInt("MCMXCIV"));
        System.out.println(solution.romanToInt("MMMXLV"));
    }
    public int romanToInt(String s) {
        int sum = 0;
        char[] charArray = s.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            switch (charArray[i]) {
                case 'I':
                    sum += 1;
                    break;
                case 'V':
                    if (i > 0 && charArray[i - 1] == 'I') {
                        sum += 3;
                        break;
                    }
                    sum += 5;
                    break;
                case 'X':
                    if (i > 0 && charArray[i - 1] == 'I') {
                        sum += 8;
                        break;
                    }
                    sum += 10;
                    break;
                case 'L':
                    if (i > 0 && charArray[i - 1] == 'X') {
                        sum += 30;
                        break;
                    }
                    sum += 50;
                    break;
                case 'C':
                    if (i > 0 && charArray[i - 1] == 'X') {
                        sum += 80;
                        break;
                    }
                    sum += 100;
                    break;
                case 'D':
                    if (i > 0 && charArray[i - 1] == 'C') {
                        sum += 300;
                        break;
                    }
                    sum += 500;
                    break;
                case 'M':
                    if (i > 0 && charArray[i - 1] == 'C') {
                        sum += 800;
                        break;
                    }
                    sum += 1000;
                    break;
                default:
                    break;
            }
        }
        return sum;

    }
}