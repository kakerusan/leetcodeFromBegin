package starStudio.easy;
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int min = 0;
        int i = arr.length / 2;
        if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]){
            return i;
        }
        while (i != 0 && i != arr.length - 1){
            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]){
                return i;
            }else if (arr[i] < arr[i - 1]){
                i = i - (i - min) / 2;
            }else {
                min = i;
                i = i + (arr.length - i) / 2;
            }
        }
        return i;


    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] arr = {0,8,9,10};
        System.out.println(solution.peakIndexInMountainArray(arr));
    }
}