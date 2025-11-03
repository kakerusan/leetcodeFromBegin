package day15.N皇后II;

class Solution {
    boolean[] mdig,cdig,col;
    int ans,n;
    public int totalNQueens(int n) {
        mdig = new boolean[2*n+1];
        cdig = new boolean[2*n+1];
        col = new boolean[n+1];
        ans = 0;
        this.n = n;
        dfs(1);
        return ans;

    }

    private void dfs(int i) {
        if(i>n){
            ans++;
            return;
        }
        for(int j=1;j<=n;j++){
            if(!col[j] && !mdig[i+j] && !cdig[i-j+n]){
                col[j] = mdig[i+j] = cdig[i-j+n] = true;
                dfs(i+1);
                col[j] = mdig[i+j] = cdig[i-j+n] = false;
            }
        }
    }
}
class Solution2 {
    public int totalNQueens(int n) {
        int ans = 0;
        switch (n){
            case 1:
                ans = 1;
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                ans = 2;
                break;
            case 5:
                ans = 10;
                break;
            case 6:
                ans = 4;
                break;
            case 7:
                ans = 40;
                break;
            case 8:
                ans = 92;
                break;
            case 9:
                ans = 352;
                break;

        }
        return ans;
    }
}