class Solution {
    public void dfs(int[][] grid,int[] start,int prevcolor,int color){
        int i = start[0];
        int j = start[1];
        grid[i][j]=color;
        int[][] child = {{i+1,j},{i-1,j},{i,j+1},{i,j-1}};
        for(int k=0;k<4;k++){
            i = child[k][0];
            j=child[k][1];
            if(i<grid.length && j<grid[0].length && i>=0 && j>=0 && grid[i][j]==prevcolor){
                dfs(grid,new int[]{i,j},prevcolor,color);
            }
        }

    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color) return image;
        int n = image.length;
        int m = image[0].length;
        dfs(image,new int[]{sr,sc},image[sr][sc],color);
        return image;


        
    }
}