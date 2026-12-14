class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        int n= s.length();
        int start =0;
        int maxlen=1;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int currlen = j-i+1;
                if(currlen > maxlen && ispalindrome(s,i,j)){
                    start = i;
                    maxlen = currlen;
                }
            }
        }
        return s.substring(start,start+maxlen);
        
    }
    public boolean ispalindrome(String s,int i,int j){

        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;

    }
}