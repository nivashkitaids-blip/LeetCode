class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int count = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (count > 0) {
                    ans.append(ch);
                }
                count++;
            } else {
                count--;
                if (count > 0) {
                    ans.append(ch);
                }
            }
        }

        return ans.toString();
    }
} 
/*class Solution {
    public String removeOuterParentheses(String s) {
        String ans = "";
        int count = 0;

        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                if (count > 0) {
                    ans += ch; // works! (ans.append(ch) will NOT compile on a String)
                }
                count++;
            } else {
                count--;
                if (count > 0) {
                    ans += ch;
                }
            }
        }

        return ans;
    }
}*/