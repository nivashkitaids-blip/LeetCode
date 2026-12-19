class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freq = new int[26];
        
        //count frequency
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }
        
        //find Maximum Frequency
        int maxFreq = 0;
        int maxCharIndex = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                maxCharIndex = i;
            }
        }
        
        //check we can rearrange or not
        if (maxFreq > (n + 1) / 2) {
            return "";
        }
        
        char[] res = new char[n]; 
        int idx = 0;
        
        //put the high frequncy element element in even index
        while (freq[maxCharIndex] > 0) {
            res[idx] = (char) ('a' + maxCharIndex);
            idx = idx + 2;
            freq[maxCharIndex]--;
        }
        
        //put the remaining element
        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                //once we reach even index end we must start with 1
                if (idx >= n) {
                    idx = 1;
                }
                res[idx] = (char) ('a' + i);
                idx = idx + 2;
                freq[i]--;
            }
        }
        
        return new String(res);
    }
}