package 螺旋矩阵;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public static void main(String[] args) {
        List<Integer> integers = new Solution().spiralOrder(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        System.out.println(integers);
        System.out.println(new Solution().spiralOrder(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}));
    }
    public List<Integer> spiralOrder(int[][] matrix) {
        int high = matrix.length;
        int width = matrix[0].length;
        ArrayList<Integer> ans = new ArrayList<>(high*width);
        int top=0,bottom=high-1;
        int left=0,right=width-1;
        while (bottom>=top && right>=left){
            for (int i = left; i <= right; i++) {
                ans.add(matrix[top][i]);
            }

            top++;
            for (int i =top; i<=bottom; i++){
                ans.add(matrix[i][right]);
            }
            right--;


            //如果还有行才遍历
            if (top<=bottom){
                for (int i = right; i >=left; i--) {
                    ans.add(matrix[bottom][i]);
                }
                bottom--;
            }
            //如果还有列才遍历
            if (right>=left){
                for (int i =bottom; i>=top;i--) {
                    ans.add(matrix[i][left]);
                }
                left++;

            }
        }

        return ans;
    }
}