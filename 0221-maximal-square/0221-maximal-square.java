class Solution {
    private int rows, cols;
    private Integer[][] memo; // stores max square side length starting at (r, c)
    private int maxSide = 0;

    public int maximalSquare(char[][] matrix) {
        rows = matrix.length;
        cols = matrix[0].length;
        memo = new Integer[rows][cols];

        helper(matrix, 0, 0);
        return maxSide * maxSide;
    }

    private int helper(char[][] matrix, int r, int c) {
        if (r >= rows || c >= cols) {
            return 0;
        }

        if (memo[r][c] == null) {
            int down = helper(matrix, r + 1, c);
            int right = helper(matrix, r, c + 1);
            int diag = helper(matrix, r + 1, c + 1);

            memo[r][c] = 0;
            if (matrix[r][c] == '1') {
                memo[r][c] = 1 + Math.min(down, Math.min(right, diag));
                maxSide = Math.max(maxSide, memo[r][c]);
            }
        }

        return memo[r][c];
    }
}