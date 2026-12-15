
import java.util.*;

class Solution {

    public void dfs(int[][] heights, int n, int m,
                    int i, int j, boolean[][] vis) {

        vis[i][j] = true;

        // Down
        if(i+1<n && heights[i+1][j]>=heights[i][j]
           && !vis[i+1][j]) {
            dfs(heights,n,m,i+1,j,vis);
        }

        // Up
        if(i-1>=0 && heights[i-1][j]>=heights[i][j]
           && !vis[i-1][j]) {
            dfs(heights,n,m,i-1,j,vis);
        }

        // Right
        if(j+1<m && heights[i][j+1]>=heights[i][j]
           && !vis[i][j+1]) {
            dfs(heights,n,m,i,j+1,vis);
        }

        // Left
        if(j-1>=0 && heights[i][j-1]>=heights[i][j]
           && !vis[i][j-1]) {
            dfs(heights,n,m,i,j-1,vis);
        }
    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] pacific = new boolean[n][m];
        boolean[][] atlantic = new boolean[n][m];

        // Pacific DFS
        for(int j=0;j<m;j++) {
            dfs(heights,n,m,0,j,pacific);
        }

        for(int i=0;i<n;i++) {
            dfs(heights,n,m,i,0,pacific);
        }

        // Atlantic DFS
        for(int j=0;j<m;j++) {
            dfs(heights,n,m,n-1,j,atlantic);
        }

        for(int i=0;i<n;i++) {
            dfs(heights,n,m,i,m-1,atlantic);
        }

        // Find common cells
        List<List<Integer>> res = new ArrayList<>();

        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {

                if(pacific[i][j] && atlantic[i][j]) {
                    res.add(Arrays.asList(i,j));
                }
            }
        }

        return res;
    }
}
