class Solution {
    public String customSortString(String order, String s) {
       /* String ans = "";
        int n = order.length();
        int m = s.length();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(order.charAt(i)==s.charAt(j)){
                    ans+=order.charAt(i);
                }
            }
        }
        for(char ch : s.toCharArray()){
            if(order.indexOf(ch)==-1){
                ans+=ch;
            }
        }
        return ans;*/
        //
        int [] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch-'a']++;
        }
        StringBuilder ans = new StringBuilder();
        for(char ch : order.toCharArray()){
            while(freq[ch-'a']>0){
                ans.append(ch);
                freq[ch-'a']--;
            }
        }
        for(int i=0;i<26;i++){
            while(freq[i]>0){
                ans.append((char)(i+'a'));
                freq[i]--;
            }
        }
        return ans.toString();

        
    }
}