class Solution {
    public void dfs(char[][]grid,int n,int m, int i,int j, boolean[][] vist){
        vist[i][j]=true;
        if(i+1<n && j<m && grid[i+1][j]=='1' && !vist[i+1][j]){
            dfs(grid,n,m,i+1,j,vist);
        }
        if(i-1 >= 0 && j<m && grid[i-1][j]=='1' && !vist[i-1][j]){
            dfs(grid,n,m,i-1,j,vist);
        }
        if(i<n && j+1<m && grid[i][j+1]=='1' && !vist[i][j+1]){
            dfs(grid,n,m,i,j+1,vist);
        }
        if(i<n && j-1 >=0 && grid[i][j-1]=='1' && !vist[i][j-1]){
            dfs(grid,n,m,i,j-1,vist);
        }

    }
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int isLandCount =0;
        boolean[][] vist = new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j =0;j<m;j++){
                if(grid[i][j]=='1' && !vist[i][j]){
                    isLandCount++;
                    dfs(grid,n,m,i,j,vist);
                }
            }
        } 
        return isLandCount;       
    }
}