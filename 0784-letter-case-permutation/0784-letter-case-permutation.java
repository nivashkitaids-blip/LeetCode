import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        solve(s.toCharArray(), 0, ans);
        return ans;
    }

    private void solve(char[] chars, int i, List<String> ans) {
        if (i == chars.length) {
            ans.add(new String(chars));
            return;
        }

        char ch = chars[i];

        // Digit ('0' to '9'): only one branch
        if (ch >= 48 && ch <= 57) {
            solve(chars, i + 1, ans);
            return;
        }

        // Branch 1: keep original character
        solve(chars, i + 1, ans);

        // Branch 2: toggle case via XOR 32 for English letters
        if ((ch >= 65 && ch <= 90) || (ch >= 97 && ch <= 122)) {
            chars[i] = (char) (ch ^ 32);
            solve(chars, i + 1, ans);
            chars[i] = ch; // backtrack
        }
    }
}