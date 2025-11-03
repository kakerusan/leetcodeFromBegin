package day16.建立四叉树;/*
// Definition for a QuadTree node.
class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    
    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }
    
    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
*/

class Solution {
    int m;
    int n;

    public Node construct(int[][] grid) {
      return build(grid,0,0,grid.length);
    }

    private Node build(int[][] grid, int i, int j, int length) {
        if (length == 1){
            return new Node(grid[i][j] == 1,true);
        }
         int half = length / 2;
        // 检查当前区域是否所有元素相同
        boolean allSame = true;
        int firstVal = grid[i][j];
        for (int x = i; x < i + length; x++) {
            for (int y = j; y < j + length; y++) {
                if (grid[x][y] != firstVal) {
                    allSame = false;
                    break;
                }
            }
            if (!allSame) break;
        }
        if (allSame){
            return new Node(firstVal == 1,true);
        }
        else {
            Node tl=build(grid,i,j,half);
            Node tr=build(grid,i,j+half,half);
            Node bl=build(grid,i+half,j,half);
            Node br=build(grid,i+half,j+half,half);
            return new Node(true,false,tl,tr,bl,br);
        }


    }
}

class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;


    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}