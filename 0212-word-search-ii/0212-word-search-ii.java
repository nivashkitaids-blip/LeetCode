import java.util.*;

class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public List<String> findWords(char[][] board, String[] words) {
        int m = board.length;
        int n = board[0].length;

        // Track board character counts and starting positions for each letter
        int[] boardCount = new int[26];
        List<int[]>[] positions = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            positions[i] = new ArrayList<>();
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int idx = board[r][c] - 'a';
                boardCount[idx]++;
                positions[idx].add(new int[]{r, c});
            }
        }

        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (word.length() > m * n) continue;

            // Prune if the board lacks enough of any required character
            int[] wordCount = new int[26];
            boolean possible = true;
            for (int i = 0; i < word.length(); i++) {
                int idx = word.charAt(i) - 'a';
                wordCount[idx]++;
                if (wordCount[idx] > boardCount[idx]) {
                    possible = false;
                    break;
                }
            }
            if (!possible) continue;

            // Search from the rarer end (first or last letter) to cut down branches
            boolean reverseSearch = boardCount[word.charAt(word.length() - 1) - 'a']
                                  < boardCount[word.charAt(0) - 'a'];
            String target = reverseSearch ? new StringBuilder(word).reverse().toString() : word;

            int startIdx = target.charAt(0) - 'a';
            for (int[] cell : positions[startIdx]) {
                if (dfs(board, target, cell[0], cell[1], 0)) {
                    result.add(word); // Always add the original unreversed word
                    break;
                }
            }
        }

        return result;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index) {
        if (index == word.length()) {
            return true;
        }

        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(index)) {
            return false;
        }

        char saved = board[r][c];
        board[r][c] = '#'; // Mark cell visited on the current path

        boolean found = false;
        for (int[] dir : DIRS) {
            if (dfs(board, word, r + dir[0], c + dir[1], index + 1)) {
                found = true;
                break;
            }
        }

        board[r][c] = saved; // Restore cell on backtrack
        return found;
    }
}