class Solution {

    public int numEnclaves(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;


        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i == 0 || i == n - 1 || j == 0 || j == m - 1) && grid[i][j] == 1) {
                    grid[i][j] = 0;
                    q.add(new int[]{i, j});
                }
            }
        }


        while (!q.isEmpty()) {
            int s = q.size();
            for (int l = 0; l < s; l++) {
                int[] temp = q.poll();
                int i = temp[0];
                int j = temp[1];

                if (i + 1 < n && grid[i + 1][j] == 1) {
                    grid[i + 1][j] = 0;
                    q.add(new int[]{i + 1, j});
                }
                if (j + 1 < m && grid[i][j + 1] == 1) {
                    grid[i][j + 1] = 0;
                    q.add(new int[]{i, j + 1});
                }
                if (i - 1 >= 0 && grid[i - 1][j] == 1) {
                    grid[i - 1][j] = 0;
                    q.add(new int[]{i - 1, j});
                }
                if (j - 1 >= 0 && grid[i][j - 1] == 1) {
                    grid[i][j - 1] = 0;
                    q.add(new int[]{i, j - 1});
                }
            }
        }
        int enclaveCount = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    enclaveCount += 1;
                }
            }
        }

        return enclaveCount;
    }
}