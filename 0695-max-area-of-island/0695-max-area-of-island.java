class Solution {

    private int dfs(int[][] grid, int n, int m, int i, int j, boolean[][] vist) {
        if (i < 0 || j < 0 || i >= n || j >= m) {
            return 0;
        }

        if (grid[i][j] == 0 || vist[i][j]) {
            return 0;
        }

        vist[i][j] = true;

        int area = 1;

        area += dfs(grid, n, m, i + 1, j, vist);
        area += dfs(grid, n, m, i - 1, j, vist);
        area += dfs(grid, n, m, i, j + 1, vist);
        area += dfs(grid, n, m, i, j - 1, vist);

        return area;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vist = new boolean[n][m];

        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !vist[i][j]) {
                    int islandArea = dfs(grid, n, m, i, j, vist);
                    maxArea = Math.max(maxArea, islandArea);
                }
            }
        }

        return maxArea;
    }
}